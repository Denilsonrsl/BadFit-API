# BadFit API

Projeto desenvolvido para a disciplina de **Banco de Dados II (BD II)** - IFPB.

A aplicação consiste em uma API REST para gerenciamento de uma academia, integrando o backend Spring Boot com o banco de dados PostgreSQL hospedado no **Supabase** e controle de acesso via **Row Level Security (RLS)**.

## 🛠️ Tecnologias Utilizadas

* Java 17
* Spring Boot
* Spring Data JPA
* PostgreSQL (**Supabase**)
* PostgreSQL **Row Level Security (RLS)**
* Swagger / OpenAPI
* Bean Validation
* Maven

## 📁 Scripts de Banco de Dados

Os scripts SQL para estrutura, segurança e povoamento do banco encontram-se na pasta `src/main/resources/`:

* **`schema.sql`**: Script DDL com a criação de todas as tabelas (`tb_usuario`, `tb_treino`, `tb_exercicio`, etc.).
* **`rls-policies.sql`**: Ativação do Row Level Security e definição das políticas de acesso por perfil (`ALUNO`, `INSTRUTOR`, `ADMIN`).
* **`data.sql`**: Povoamento inicial com dados de teste.

## 🔐 Segurança e Níveis de Acesso (RLS)

A camada de banco de dados utiliza RLS para garantir a privacidade e restrição de dados:
* **ALUNO**: Visualiza apenas seus próprios treinos, avaliações físicas e mensalidades.
* **INSTRUTOR**: Gerencia exercícios, cria treinos e registra avaliações físicas para os alunos.
* **ADMIN**: Possui acesso total de leitura e escrita em todas as tabelas do sistema.

## ⚙️ Configuração do Banco de Dados

O projeto está configurado para conectar ao **Supabase**. As credenciais podem ser definidas no `application.properties` ou via variáveis de ambiente:

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```

## Cache-aside em `GET /api/exercicios/{id}`

Foi aplicada a estratégia **cache-aside** na busca de exercício por id (`ExercicioService.buscarPorId`).

**Como funciona**
1. A requisição chega ao service, que procura o exercício no cache.
2. *Cache hit*: devolve o valor guardado, sem consultar o banco.
3. *Cache miss*: consulta o banco, guarda o resultado no cache e devolve.
4. `atualizar` e `excluir` removem a entrada do cache (invalidação), para a leitura seguinte buscar o dado atual.

**Decisões**
- Cache em memória com Caffeine (o projeto não tinha Redis). TTL de 5 minutos e no máximo 500 entradas.
- Endpoint escolhido porque o catálogo de exercícios muda pouco e é igual para todos os usuários, sem risco de entregar dado de uma pessoa a outra.
- A listagem (`GET /api/exercicios`) não usa cache, pois depende de página, tamanho e filtro.
- `null` (id inexistente) não é guardado no cache.
- Limitação: o cache vive na memória de cada instância da API. Com várias instâncias, cada uma teria o seu, e um cache compartilhado (ex.: Redis) seria o próximo passo.

**Como validar** (com a API rodando em `localhost:8080`; as mensagens `CACHE ...` aparecem no console)
```bash
curl http://localhost:8080/api/exercicios/1   # CACHE MISS (consulta o banco)
curl http://localhost:8080/api/exercicios/1   # CACHE HIT (sem novo select)
```
Invalidação: crie um exercício (`POST`), leia (`MISS`, `HIT`), altere com `PUT` (`INVALIDATE`) e leia de novo: deve vir o dado novo (`MISS`). Depois exclua com `DELETE` (`INVALIDATE`).

Expiração: espere mais de 5 minutos após uma leitura e leia de novo: deve aparecer `CACHE MISS`.

## ☁️ Object Store (Supabase Storage via protocolo S3)

A API envia arquivos para um bucket privado (`badfit-files`) do Supabase Storage usando o protocolo S3 (AWS SDK v2).
A tabela `tb_usuario` guarda apenas a `foto_key` (caminho do objeto no bucket).

Variáveis de ambiente necessárias (não versionar):

DB_PASSWORD, S3_ENDPOINT, S3_ACCESS_KEY_ID, S3_SECRET_ACCESS_KEY


SQL: `ALTER TABLE tb_usuario ADD COLUMN IF NOT EXISTS foto_key VARCHAR(255);`

Endpoints:
- `POST   /api/usuarios/{id}/foto` (multipart, campo `arquivo`): envia a foto
- `GET    /api/usuarios/{id}/foto`: URL assinada temporária (10 min)
- `DELETE /api/usuarios/{id}/foto`: remove a foto
- `POST/GET/DELETE /storage/...`: endpoints genéricos de upload/URL/remoção

## 🗃️ Tabelas das entidades

O banco do Supabase tinha só as tabelas `tb_*` antigas (`schema.sql`). As entidades atuais (`Aluno`, `Instrutor`, `Plano`, `Matricula`, `Pagamento`, `Ficha`, `ItemFicha`) precisam das tabelas criadas em `src/main/resources/tabelas-entidades.sql`. Rode esse script uma vez no SQL Editor do Supabase (não altera nem apaga as `tb_*`). Como o projeto usa `ddl-auto=none`, o Hibernate não cria tabelas sozinho.

## 🔐 Bloqueio otimista em `PUT /api/pagamentos/{id}` (ACID: isolamento)

**Problema:** dois usuários abrem o mesmo pagamento, cada um altera e salva. Sem controle, o último a salvar apaga a alteração do primeiro sem aviso (*lost update*).

**Solução:** `Pagamento` tem um campo `@Version Long version`. O banco guarda um número de versão por linha e ele sobe a cada alteração.

1. O `GET` devolve o pagamento com a `version` atual.
2. O `PUT` precisa enviar a `version` que o cliente leu.
3. `PagamentoService.atualizar` compara com a versão do banco. Se forem diferentes, lança `ObjectOptimisticLockingFailureException`.
4. Mesmo que duas requisições passem pela comparação ao mesmo tempo, o JPA grava com `UPDATE ... WHERE id = ? AND version = ?`. Se nenhuma linha for atualizada, o conflito também é detectado.
5. O `GlobalExceptionHandler` traduz o conflito em **409 Conflict**. Se a `version` não for enviada, a resposta é **400**.

**Por que otimista:** conflito em pagamento é raro, então ninguém é travado de antemão. Só se confere a versão na hora de gravar. No bloqueio pessimista (`SELECT ... FOR UPDATE`) a linha ficaria travada enquanto alguém edita.

**Como validar** (API em `localhost:8080`):
```bash
# 1. cria: a resposta traz "version":0
curl -s -X POST http://localhost:8080/api/pagamentos -H "Content-Type: application/json" -d '{"valorPago":100.0,"status":"PENDENTE"}'

# 2. atualiza com a versão lida: 200, e a versão sobe para 1
curl -s -X PUT http://localhost:8080/api/pagamentos/1 -H "Content-Type: application/json" -d '{"version":0,"valorPago":100.0,"status":"PAGO"}'

# 3. repete com a versão antiga (0): 409 "Conflito de versão"
curl -s -X PUT http://localhost:8080/api/pagamentos/1 -H "Content-Type: application/json" -d '{"version":0,"valorPago":999.0,"status":"PENDENTE"}'

# limpeza
curl -s -X DELETE http://localhost:8080/api/pagamentos/1
```
(troque o `1` pelo `id` devolvido no passo 1, se for outro).

## ⚡ Disponibilidade e baixa latência em `GET /api/planos/{id}` (CAP / BASE / PACELC)

Esta leitura prioriza **responder rápido e continuar respondendo**, mesmo que o dado esteja um pouco desatualizado (consistência eventual).

`PlanoService.buscarPorId` segue esta ordem:
1. **Cópia recente em memória** (TTL padrão de 5 minutos): responde sem ir ao banco (`CACHE HIT`).
2. **Sem cópia recente:** consulta o banco com **tempo limite de 2 segundos** e guarda o resultado (`CACHE MISS`).
3. **Banco falhou ou demorou além do limite:** devolve a **última cópia conhecida**, mesmo velha (`STALE`). É a escolha por disponibilidade.
4. **Banco indisponível e nenhuma cópia guardada:** **503 Service Unavailable** com mensagem clara, em vez de erro genérico.

**Read-your-writes:** ao criar ou editar um plano, o cache recebe o valor novo na hora, então quem escreveu não lê o valor antigo. Ao excluir, a cópia é removida.

O TTL pode ser mudado com `planos.cache.ttl-segundos` (variável de ambiente `PLANOS_CACHE_TTL_SEGUNDOS`).

### Escolha por operação

A aula mostra que a escolha entre consistência e disponibilidade é de projeto e feita **por operação**. O projeto usa um único Postgres, então aqui isso é aplicado como decisão sobre o que fazer quando o banco falha ou demora.

| Operação | Prioridade | Na falha ou concorrência | Termos da aula |
|---|---|---|---|
| `PUT /api/pagamentos/{id}` | Consistência | Recusa com 409 em vez de sobrescrever | ACID (isolamento), C |
| `GET /api/planos/{id}` | Disponibilidade e latência | Responde com a última cópia conhecida | AP, BASE, EL (PACELC) |

Dinheiro precisa ser exato, então o pagamento recusa o conflito. O catálogo de planos muda pouco e segundos de atraso custam pouco, então o plano prefere responder.

**Como validar** (use `PLANOS_CACHE_TTL_SEGUNDOS=5` ao subir a API, para o cache vencer rápido):
```bash
curl -s -X POST http://localhost:8080/api/planos -H "Content-Type: application/json" -d '{"nome":"Plano Teste AP","valor":99.9,"duracao":30}'
curl -s http://localhost:8080/api/planos/1   # CACHE HIT (log da API)
```
Espere mais de 5 segundos e simule o banco fora do ar no SQL Editor (**só em ambiente de teste**; sempre desfaça depois):
```sql
ALTER TABLE plano RENAME TO plano_tmp;
```
```bash
curl -s http://localhost:8080/api/planos/1     # ainda responde: STALE (log da API)
curl -s http://localhost:8080/api/planos/999   # 503: nunca foi lido, não há cópia
```
```sql
ALTER TABLE plano_tmp RENAME TO plano;
```

**Limitações**
- O cache vive na memória de cada instância e se perde ao reiniciar. Com várias instâncias, cada uma teria o seu, e um cache compartilhado (ex.: Redis) seria o próximo passo.
- A cópia antiga só é usada quando o banco falha. Alterações feitas direto no banco (fora da API) só aparecem depois do TTL.
- A consulta com tempo limite roda em outra thread (`CompletableFuture`). A thread pode continuar esperando o banco depois que a API já respondeu.

## LLM Wiki dos laboratorios

Ver a pasta `llm-wiki/` (padrao OKF, ideia de Karpathy).

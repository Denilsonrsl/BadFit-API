# Conceitos

* [ACID vs BASE](acid-vs-base.md) - Dois conjuntos de garantias: transações rígidas (ACID) ou disponibilidade com consistência eventual (BASE).
* [Cache-aside](cache-aside.md) - A aplicação consulta o cache primeiro; no miss, lê o banco, grava no cache com TTL e responde.
* [CAP e PACELC](cap-pacelc.md) - Trade-offs de sistemas distribuídos: consistência vs disponibilidade na partição e latência vs consistência no resto do tempo.
* [Embedding vs referencing (MongoDB)](embedding-vs-referencing.md) - Decisão central do schema design em documentos: embutir dados no documento ou referenciá-los por _id.
* [Armazenamento de objetos](object-storage.md) - Armazena arquivos (blobs) em buckets, endereçados por key e acessados por uma API como a do S3.
* [Bloqueio otimista](optimistic-locking.md) - Controle de concorrência por número de versão: não trava ninguém, mas recusa a gravação baseada em dado já alterado.
* [URL assinada (presigned URL)](presigned-url.md) - Link temporário, assinado com as credenciais da aplicação, que dá acesso a um objeto de bucket privado.
* [Row Level Security (RLS)](rls.md) - Recurso do PostgreSQL que limita as linhas visíveis ou alteráveis por política, por tabela e por papel.
* [Escada de escalabilidade de SGBDR](scaling-ladder.md) - Ordem recomendada: medir, consultas e índices, cache, réplicas de leitura, partições e filas, sharding.
* [Stale fallback (degradação controlada)](stale-fallback.md) - Quando a fonte falha, responder com a última cópia conhecida; sem cópia, falhar com 503 e mensagem clara.

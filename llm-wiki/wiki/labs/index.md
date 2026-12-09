# Laboratórios

* [Lab: bloqueio otimista e disponibilidade (ACID e CAP)](bloqueio-otimista-e-disponibilidade.md) - @Version em Pagamento (409 em conflito) e leitura de Plano com cache, fallback com cópia antiga e resposta 503.
* [Lab: cache-aside em um endpoint](cache-aside.md) - Cache em memória na leitura de planos (GET /api/planos/{id}), com TTL de 5 minutos e atualização do cache nas escritas.
* [Lab: escalabilidade de bancos de dados (pesquisa e apresentação)](escalabilidade.md) - Resumo da escada de escalabilidade do material do professor: começar simples e escalar conforme gargalos medidos.
* [Lab: MongoDB e modelagem orientada a documentos](mongodb-modelagem.md) - Conversão do modelo ER de BD I (8 entidades) em 5 coleções no MongoDB Atlas, com embedding, referencing e índices.
* [Lab: object store com Supabase Storage via protocolo S3](object-store-s3.md) - API Spring Boot enviando arquivos a um bucket privado do Supabase Storage com AWS SDK v2; foto de usuário guardada por key.
* [Lab: RLS e políticas no Supabase](rls-supabase.md) - Row Level Security habilitado nas 8 tabelas do BadFit, com políticas por perfil (ADMIN, INSTRUTOR, ALUNO).

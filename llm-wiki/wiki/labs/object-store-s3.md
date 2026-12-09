---
type: Lab
title: "Lab: object store com Supabase Storage via protocolo S3"
description: "API Spring Boot enviando arquivos a um bucket privado do Supabase Storage com AWS SDK v2; foto de usuário guardada por key."
tags: [s3, supabase, storage, spring]
status: stable
generated: { by: claude/sonnet-5.5, at: 2026-12-09T12:00:00Z }
sources:
  - id: enunciados
    resource: "raw/enunciados.md"
    title: "Enunciados dos laboratórios (Classroom)"
  - id: relatorio
    resource: "raw/relatorio-final-badfit-api.pdf"
    title: "Relatório final do projeto BadFit API"
---

# Objetivo
Adicionar um [object store](/concepts/object-storage.md) ao projeto, usando Supabase Storage e o protocolo S3 para a comunicação.[^enunciados]

# Solução
* Bucket privado `badfit-files`; protocolo S3 habilitado no Supabase (endpoint `.../storage/v1/s3`, região `ca-central-1`) e uma access key gerada para a API.
* [AWS SDK v2](/technologies/aws-sdk-s3.md) (`s3:2.28.29`) com `endpointOverride` e acesso *path-style*; credenciais por variáveis de ambiente (`S3_ENDPOINT`, `S3_ACCESS_KEY_ID`, `S3_SECRET_ACCESS_KEY`).
* Classes `S3Config`, `StorageService` (upload com nome UUID, [URL assinada](/concepts/presigned-url.md) de 10 minutos e exclusão) e `StorageController` (`/storage`).
* Integração ao domínio: coluna `foto_key` em `tb_usuario` e endpoints `POST/GET/DELETE /api/usuarios/{id}/foto`; o banco guarda só a referência (key) do arquivo.

# Testes
Upload com resposta 200 e key retornada, arquivo visível no bucket, URL assinada abrindo a imagem e `foto_key` gravada no usuário testado.[^relatorio]

# Pontos de atenção
* A access key concede acesso total aos buckets e ignora o [RLS](/concepts/rls.md): o segredo fica só em variável de ambiente.
* Versões muito novas do SDK podem enviar checksums que serviços S3-compatíveis não aceitam; por isso a versão foi fixada.

[^enunciados]: Enunciados dos laboratórios (Classroom)
[^relatorio]: Relatório final do projeto BadFit API

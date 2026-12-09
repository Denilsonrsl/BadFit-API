---
type: Technology
title: "Supabase"
description: "Plataforma com PostgreSQL gerenciado, Auth e Storage (com protocolo S3), usada no BadFit."
tags: [supabase, postgres]
status: stable
generated: { by: claude/sonnet-5.5, at: 2026-12-09T12:00:00Z }
---

* Banco PostgreSQL do BadFit, com [RLS](/concepts/rls.md) nas tabelas `tb_*`.
* **Storage:** buckets, com acesso por protocolo S3 (endpoint e região no painel; access keys que ignoram o RLS). Ver [Lab: object store](/labs/object-store-s3.md).
* **SQL Editor:** usado para criar colunas e conferir dados.
* Conexão da API pelo pooler (porta 6543), com a senha em variável de ambiente.

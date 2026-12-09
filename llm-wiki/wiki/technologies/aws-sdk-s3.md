---
type: Technology
title: "AWS SDK for Java v2 (S3)"
description: "Biblioteca usada para falar o protocolo S3 com o Supabase Storage."
tags: [s3, java]
status: stable
generated: { by: claude/sonnet-5.5, at: 2026-12-09T12:00:00Z }
---

* Dependência `software.amazon.awssdk:s3:2.28.29`.
* `S3Client` (put, delete) e `S3Presigner` (URL assinada), com `endpointOverride` para o endpoint do Supabase e *path-style* habilitado.
* Versão fixada para evitar incompatibilidades de checksum com serviços S3-compatíveis.
* Uso: [Lab: object store](/labs/object-store-s3.md).

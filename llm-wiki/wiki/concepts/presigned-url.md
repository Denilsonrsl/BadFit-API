---
type: Concept
title: "URL assinada (presigned URL)"
description: "Link temporário, assinado com as credenciais da aplicação, que dá acesso a um objeto de bucket privado."
tags: [s3, seguranca]
status: stable
generated: { by: claude/sonnet-5.5, at: 2026-12-09T12:00:00Z }
---

* A API gera a URL com assinatura (no S3, AWS Signature V4) e um tempo de validade.
* Quem tem o link acessa o objeto até expirar; depois, o acesso falha.
* Permite manter o bucket **privado** e ainda entregar arquivos ao cliente.
* No BadFit a validade é de 10 minutos ([Lab: object store](/labs/object-store-s3.md)).

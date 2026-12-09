---
type: Concept
title: "Armazenamento de objetos"
description: "Armazena arquivos (blobs) em buckets, endereçados por key e acessados por uma API como a do S3."
tags: [s3, storage]
status: stable
generated: { by: claude/sonnet-5.5, at: 2026-12-09T12:00:00Z }
sources:
  - id: slides-escalando
    resource: "raw/escalando-SGBDR.pdf"
    title: "Slides do professor: escalando SGBDR"
---

# Ideia
Arquivos grandes ficam fora do banco relacional, em um **bucket**; cada objeto tem uma **key** (caminho). O banco guarda apenas a referência.

# Por que
Mantém o banco leve, escala o armazenamento de forma independente e permite servir arquivos por URL. O material da aula cita o armazenamento de objetos como armazenamento especializado para arquivos grandes.[^slides-escalando]

# Protocolo S3
API de fato padrão para objetos (PUT, GET, DELETE, URL assinada), implementada por vários serviços, como o Supabase Storage.

# No BadFit
Ver [Lab: object store](/labs/object-store-s3.md) e [URL assinada](/concepts/presigned-url.md).

[^slides-escalando]: Slides do professor: escalando SGBDR

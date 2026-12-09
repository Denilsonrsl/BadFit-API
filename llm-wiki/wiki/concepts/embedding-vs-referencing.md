---
type: Concept
title: "Embedding vs referencing (MongoDB)"
description: "Decisão central do schema design em documentos: embutir dados no documento ou referenciá-los por _id."
tags: [mongodb, modelagem, nosql]
status: stable
generated: { by: claude/sonnet-5.5, at: 2026-12-09T12:00:00Z }
sources:
  - id: slides-mongo
    resource: "raw/Slides_Mongo_no_design_system.pdf"
    title: "Slides do professor: MongoDB e design de schema"
---

# Embedding
O dado fica dentro do documento principal. Indicado quando é lido junto, a quantidade é limitada e só faz sentido dentro do pai (ex.: itens de uma ficha).

# Referencing
O documento guarda o `_id` de outro. Indicado para dados compartilhados e reutilizados ou que podem crescer sem limite (ex.: fichas de um aluno).

# Critérios do material da aula
Padrões de consulta, simplicidade, relacionamentos, consultas conjuntas, atualizações, cardinalidade, duplicação, tamanho e crescimento do documento.[^slides-mongo]

# Extended reference
Copiar um resumo (nome e valor do plano) no documento que o usa evita `$lookup` e preserva o histórico: mudar o valor do plano não altera matrículas antigas.

# No BadFit
Ver [Lab: MongoDB](/labs/mongodb-modelagem.md).

[^slides-mongo]: Slides do professor: MongoDB e design de schema

---
type: Lab
title: "Lab: cache-aside em um endpoint"
description: "Cache em memória na leitura de planos (GET /api/planos/{id}), com TTL de 5 minutos e atualização do cache nas escritas."
tags: [cache, spring, latencia]
status: stable
generated: { by: claude/sonnet-5.5, at: 2026-12-09T12:00:00Z }
sources:
  - id: enunciados
    resource: "raw/enunciados.md"
    title: "Enunciados dos laboratórios (Classroom)"
  - id: doc-lock
    resource: "raw/BadFit_API_Bloqueio_Otimista_e_Disponibilidade__ACID_e_CAP_.pdf"
    title: "Documento de bloqueio otimista e disponibilidade"
---

# Objetivo
Adicionar a estratégia [cache-aside](/concepts/cache-aside.md) a um caso de uso de algum endpoint do projeto.[^enunciados]

# Implementação no BadFit
O endpoint `GET /api/planos/{id}` é um bom candidato: leitura frequente e dado que muda pouco.
* **Hit:** existe cópia recente (TTL de 5 minutos) e a API responde sem consultar o banco.
* **Miss:** não existe cópia recente; a API consulta o banco e guarda o resultado no cache.
* **Escritas:** criar ou editar atualiza o cache na hora; excluir remove a cópia.

O mesmo cache foi estendido no lab de [disponibilidade e bloqueio otimista](/labs/bloqueio-otimista-e-disponibilidade.md) com limite de tempo e resposta de contingência ([stale fallback](/concepts/stale-fallback.md)).[^doc-lock]

[^enunciados]: Enunciados dos laboratórios (Classroom)
[^doc-lock]: Documento de bloqueio otimista e disponibilidade

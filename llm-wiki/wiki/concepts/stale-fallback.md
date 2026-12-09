---
type: Concept
title: "Stale fallback (degradação controlada)"
description: "Quando a fonte falha, responder com a última cópia conhecida; sem cópia, falhar com 503 e mensagem clara."
tags: [disponibilidade, cache]
status: stable
generated: { by: claude/sonnet-5.5, at: 2026-12-09T12:00:00Z }
---

* Banco lento ou fora: devolver a última cópia guardada no cache, mesmo velha.
* Sem cópia: **503 Service Unavailable**, em vez de erro genérico.
* Limite de tempo na consulta (no BadFit, 2 s) evita esperar indefinidamente.
* Limitações: o cache é por instância e a cópia antiga só entra em ação na falha; alterações feitas direto no banco só aparecem após o TTL.

Ver [Lab](/labs/bloqueio-otimista-e-disponibilidade.md).

---
type: Lab
title: "Lab: bloqueio otimista e disponibilidade (ACID e CAP)"
description: "@Version em Pagamento (409 em conflito) e leitura de Plano com cache, fallback com cópia antiga e resposta 503."
tags: [acid, cap, jpa, cache]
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
Adotar [bloqueio otimista](/concepts/optimistic-locking.md) em uma operação e uma estratégia de disponibilidade e baixa latência em um endpoint.[^enunciados]

# Parte 1: pagamento (consistência)
* `Pagamento` ganhou `@Version Long version`. O GET devolve a versão; o PUT precisa enviá-la.
* Versão diferente da do banco: atualização recusada com **409 Conflict**; sem versão: 400.
* Teste: `POST` -> version 0; `PUT` com 0 -> 200 (version 1); novo `PUT` com 0 -> 409.

# Parte 2: plano (disponibilidade e latência)
1. Cópia recente em memória (TTL 5 min): responde sem ir ao banco.
2. Sem cópia: consulta o banco com limite de 2 s e guarda o resultado.
3. Banco falhou ou demorou: devolve a última cópia conhecida ([stale fallback](/concepts/stale-fallback.md)).
4. Sem banco e sem cópia: **503 Service Unavailable**.
* Teste: com a tabela `plano` renomeada temporariamente, o plano já lido respondeu 200 e um plano nunca lido respondeu 503.

# Por operação, não por sistema
Dinheiro precisa ser exato (consistência); o catálogo de planos muda pouco (disponibilidade). Ver [ACID vs BASE](/concepts/acid-vs-base.md) e [CAP e PACELC](/concepts/cap-pacelc.md).[^doc-lock]

[^enunciados]: Enunciados dos laboratórios (Classroom)
[^doc-lock]: Documento de bloqueio otimista e disponibilidade

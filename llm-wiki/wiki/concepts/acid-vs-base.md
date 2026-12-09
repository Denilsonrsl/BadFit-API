---
type: Concept
title: "ACID vs BASE"
description: "Dois conjuntos de garantias: transações rígidas (ACID) ou disponibilidade com consistência eventual (BASE)."
tags: [acid, base, consistencia]
status: stable
generated: { by: claude/sonnet-5.5, at: 2026-12-09T12:00:00Z }
---

* **ACID:** Atomicidade, Consistência, Isolamento e Durabilidade.
* **BASE:** *Basically Available, Soft state, Eventual consistency*.
* A escolha é **por operação**: ACID onde o erro custa caro (pagamentos); BASE onde segundos de atraso custam pouco (catálogo de planos).

Ver [CAP e PACELC](/concepts/cap-pacelc.md).

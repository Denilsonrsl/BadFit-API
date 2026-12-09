---
type: Concept
title: "CAP e PACELC"
description: "Trade-offs de sistemas distribuídos: consistência vs disponibilidade na partição e latência vs consistência no resto do tempo."
tags: [cap, pacelc, distribuidos]
status: stable
generated: { by: claude/sonnet-5.5, at: 2026-12-09T12:00:00Z }
---

* **CAP:** havendo partição, é preciso escolher entre consistência (C) e disponibilidade (A).
* **PACELC:** se há partição (P), escolha A ou C; senão (E), escolha latência (L) ou consistência (C).
* Um pagamento tende a **PC/EC** (recusa o conflito); a leitura de plano tende a **PA/EL** (responde rápido e continua respondendo).
* No BadFit há um único Postgres; CAP e PACELC foram aplicados como **decisão de projeto** sobre o que fazer quando o banco falha ou demora.

Ver [ACID vs BASE](/concepts/acid-vs-base.md) e [stale fallback](/concepts/stale-fallback.md).

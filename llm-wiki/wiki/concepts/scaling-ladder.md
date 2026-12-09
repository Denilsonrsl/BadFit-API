---
type: Concept
title: "Escada de escalabilidade de SGBDR"
description: "Ordem recomendada: medir, consultas e índices, cache, réplicas de leitura, partições e filas, sharding."
tags: [escalabilidade, sgbdr]
status: stable
generated: { by: claude/sonnet-5.5, at: 2026-12-09T12:00:00Z }
sources:
  - id: slides-escalando
    resource: "raw/escalando-SGBDR.pdf"
    title: "Slides do professor: escalando SGBDR"
---

# Princípio
Começar simples e adicionar complexidade só com demanda real e gargalo observável; cada componente novo traz custo de coordenação, falhas, depuração e operação.[^slides-escalando]

# Bloco 1: esgotar o simples
Medir gargalos; escala vertical (CPU e RAM); *connection pools*; índices; [cache](/concepts/cache-aside.md).

# Bloco 2: distribuir leituras
Réplicas de leitura com o primário cuidando das escritas; atenção ao *replication lag*; distribuir escritas é mais difícil que distribuir leituras.

# Bloco 3: reorganizar dados e processamento
*Sharding* (cuidado com *hot shards* e consultas entre shards); filas e workers; particionamento de tabelas; armazenamento especializado (Redis, Elasticsearch, [objetos](/concepts/object-storage.md), bancos colunares).

# Ordem sugerida
Consultas e índices, cache, réplicas de leitura, partições e filas, sharding.

[^slides-escalando]: Slides do professor: escalando SGBDR

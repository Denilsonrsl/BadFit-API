---
type: Concept
title: "Bloqueio otimista"
description: "Controle de concorrência por número de versão: não trava ninguém, mas recusa a gravação baseada em dado já alterado."
tags: [acid, concorrencia, jpa]
status: stable
generated: { by: claude/sonnet-5.5, at: 2026-12-09T12:00:00Z }
---

# Problema (lost update)
Dois usuários leem o mesmo registro, alteram e salvam; sem controle, o último apaga a alteração do primeiro.

# Solução
Uma coluna de versão (`@Version` no JPA) sobe a cada alteração. A gravação é feita com `UPDATE ... WHERE id = ? AND version = ?`; se nenhuma linha for afetada, houve conflito e a API responde **409**.

# Otimista vs pessimista
O pessimista trava o registro antes (`SELECT ... FOR UPDATE`). O otimista só confere na hora de gravar e compensa quando conflitos são raros.

# No BadFit
Aplicado em Pagamento ([Lab](/labs/bloqueio-otimista-e-disponibilidade.md)).

---
type: Concept
title: "Cache-aside"
description: "A aplicação consulta o cache primeiro; no miss, lê o banco, grava no cache com TTL e responde."
tags: [cache, latencia]
status: stable
generated: { by: claude/sonnet-5.5, at: 2026-12-09T12:00:00Z }
---

# Fluxo
1. Recebe a requisição e procura no cache.
2. **Hit** (valor válido): responde sem tocar o banco.
3. **Miss**: consulta o banco.
4. Grava no cache com expiração (**TTL**) e responde.

# Invalidação
Ao alterar o dado original, atualizar ou remover a entrada do cache; senão a informação antiga permanece até o TTL. O TTL limita o dano de uma invalidação esquecida.

# Cuidados
* Não cachear dados sensíveis em cache compartilhado sem considerar autorização e escopo.
* Testar hit, miss e invalidação.
* Cache em memória é por instância e se perde ao reiniciar; cache compartilhado (ex.: Redis) é o próximo passo.

# No BadFit
Ver [Lab: cache-aside](/labs/cache-aside.md).

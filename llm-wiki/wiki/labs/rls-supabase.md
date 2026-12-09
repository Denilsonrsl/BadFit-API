---
type: Lab
title: "Lab: RLS e políticas no Supabase"
description: "Row Level Security habilitado nas 8 tabelas do BadFit, com políticas por perfil (ADMIN, INSTRUTOR, ALUNO)."
tags: [supabase, postgres, seguranca, rls]
status: stable
generated: { by: claude/sonnet-5.5, at: 2026-12-09T12:00:00Z }
sources:
  - id: enunciados
    resource: "raw/enunciados.md"
    title: "Enunciados dos laboratórios (Classroom)"
  - id: relatorio
    resource: "raw/relatorio-final-badfit-api.pdf"
    title: "Relatório final do projeto BadFit API"
---

# Objetivo
Criar o banco no Supabase, ativar o [RLS](/concepts/rls.md), criar políticas conforme as regras de negócio, entregar o script SQL e adicionar o professor como developer do projeto.[^enunciados]

# O que foi feito
* Coluna `auth_user_id` em `tb_usuario`, com chave estrangeira para `auth.users` e índice único parcial (vínculo com o Supabase Auth).
* Funções `badfit_current_user_id()` e `badfit_current_user_role()`, que identificam o usuário autenticado e o perfil.
* RLS habilitado em `tb_usuario`, `tb_exercicio`, `tb_treino`, `tb_item_treino`, `tb_ficha_treino`, `tb_agendamento`, `tb_avaliacao_fisica` e `tb_mensalidade`.
* Políticas de consulta, inserção, atualização e exclusão: **ALUNO** vê só os próprios treinos, avaliações e mensalidades; **INSTRUTOR** gerencia exercícios, cria treinos e registra avaliações; **ADMIN** tem acesso total.
* Scripts no repositório: `schema.sql`, `rls-policies.sql` e `data.sql` (em `src/main/resources/`).[^relatorio]

# Limitações registradas
* Na verificação feita, nenhum usuário do BadFit estava vinculado a uma conta em `auth.users`; a execução sem erro prova que o script foi aceito, não que todos os cenários de autorização foram testados.
* RLS filtra linhas, não colunas: dados sensíveis (como `senha`) precisam de outra proteção.

# Relacionado
[Supabase](/technologies/supabase.md), [BadFit API](/projects/badfit-api.md).

[^enunciados]: Enunciados dos laboratórios (Classroom)
[^relatorio]: Relatório final do projeto BadFit API

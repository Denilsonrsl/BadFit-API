---
type: Concept
title: "Row Level Security (RLS)"
description: "Recurso do PostgreSQL que limita as linhas visíveis ou alteráveis por política, por tabela e por papel."
tags: [postgres, seguranca]
status: stable
generated: { by: claude/sonnet-5.5, at: 2026-12-09T12:00:00Z }
---

# Definição
Com RLS, o banco aplica **políticas** que decidem quais linhas cada papel pode ler (`USING`) ou gravar (`WITH CHECK`), independentemente da aplicação.

# Uso básico
```sql
ALTER TABLE tb_treino ENABLE ROW LEVEL SECURITY;
CREATE POLICY aluno_ve_proprios ON tb_treino
  FOR SELECT USING (aluno_id = badfit_current_user_id());
```

# Regras importantes
* Com RLS ligado e **sem** políticas, papéis sujeitos a ele não acessam nada (negação por padrão).
* Papéis com `BYPASSRLS` e o dono da tabela (sem `FORCE ROW LEVEL SECURITY`) ignoram as políticas. No Supabase, chaves de acesso S3 também ignoram o RLS.
* RLS controla **linhas**, não colunas.

# No BadFit
Ver [Lab: RLS](/labs/rls-supabase.md).

---
type: Lab
title: "Lab: MongoDB e modelagem orientada a documentos"
description: "Conversão do modelo ER de BD I (8 entidades) em 5 coleções no MongoDB Atlas, com embedding, referencing e índices."
tags: [mongodb, nosql, modelagem]
status: stable
generated: { by: claude/sonnet-5.5, at: 2026-12-09T12:00:00Z }
sources:
  - id: enunciados
    resource: "raw/enunciados.md"
    title: "Enunciados dos laboratórios (Classroom)"
  - id: slides-mongo
    resource: "raw/Slides_Mongo_no_design_system.pdf"
    title: "Slides do professor: MongoDB e design de schema"
  - id: doc-mongo
    resource: "raw/Modelagem_NoSQL_Orientada_a_Documentos_-_MongoDB__BadFit_.pdf"
    title: "Documento de modelagem MongoDB (BadFit)"
---

# Objetivo
Criar um banco no MongoDB e converter o modelo conceitual de BD I em um modelo orientado a documentos, seguindo boas práticas.[^enunciados]

# Resultado
O banco `BadFit` no [MongoDB Atlas](/technologies/mongodb-atlas.md) tem **5 coleções**: `alunos`, `planos`, `instrutores`, `exercicios` e `fichas`.

| Entidade do ER | Decisão |
|---|---|
| Matrícula | Embutida em `alunos.matriculas[]` |
| Pagamento | Embutido em `matriculas[].pagamentos[]` |
| Plano | Coleção própria + cópia resumida na matrícula |
| Ficha | Coleção própria, referencia o aluno por `alunoId` |
| Item de ficha | Embutido em `fichas.itens[]` |
| Instrutor, exercício | Coleções próprias (catálogos reutilizados) |

As decisões seguem os critérios de [embedding vs referencing](/concepts/embedding-vs-referencing.md): o que é lido junto e cresce pouco fica embutido; o que é compartilhado ou cresce sem limite fica referenciado.

# Índices e testes
* Únicos em `alunos.cpf` e `instrutores.cpf`; comum em `fichas.alunoId`.
* Consultas de teste: aluno por CPF, alunos com pagamento pendente, fichas de um aluno e fichas por grupo muscular.[^doc-mongo]

[^enunciados]: Enunciados dos laboratórios (Classroom)
[^slides-mongo]: Slides do professor: MongoDB e design de schema
[^doc-mongo]: Documento de modelagem MongoDB (BadFit)

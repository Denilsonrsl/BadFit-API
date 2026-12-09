---
type: Reference
title: "LLM Wiki (Karpathy) e Open Knowledge Format"
description: "Como a ideia de wiki mantida por LLM e o padrão OKF da Google Cloud orientam esta wiki."
tags: [okf, llm-wiki, karpathy]
status: stable
generated: { by: claude/sonnet-5.5, at: 2026-12-09T12:00:00Z }
sources:
  - id: karpathy
    resource: "https://gist.github.com/karpathy/442a6bf555914893e9891c11519de94f"
    title: "Andrej Karpathy, LLM Wiki (gist)"
  - id: okf
    resource: "https://github.com/GoogleCloudPlatform/open-knowledge-format"
    title: "Open Knowledge Format (repositório e especificação)"
---

# LLM Wiki (Karpathy)
Em vez de recuperar trechos brutos a cada pergunta (RAG), um LLM lê as fontes uma vez e mantém uma **wiki persistente** de páginas Markdown ligadas entre si: atualiza referências cruzadas, resumos e contradições. O humano escolhe as fontes e faz as perguntas; o LLM faz a escrita e a manutenção. Camadas: **fontes brutas** (imutáveis), **wiki** (gerada pelo LLM) e **esquema** (instruções, aqui o `AGENTS.md`). Operações: *ingest*, *query* e *lint*.[^karpathy]

# Open Knowledge Format (OKF)
Especificação aberta da Google Cloud (junho de 2026) que formaliza esse padrão: um *bundle* é uma pasta de arquivos Markdown; cada arquivo é um conceito com frontmatter YAML e o único campo obrigatório é `type`. O ID do conceito é o caminho do arquivo sem `.md`; links Markdown formam o grafo; `index.md` e `log.md` são nomes reservados. A versão 0.2 acrescentou campos de proveniência e confiança (`sources`, `generated`, `verified`, `status`, `stale_after`).[^okf]

# Como esta wiki aplica
* `wiki/` é o bundle OKF 0.2; `raw/` guarda as fontes; `AGENTS.md` é o esquema.
* Conteúdo gerado por LLM fica sem `verified`; só uma pessoa deve acrescentar `verified: - { by: human:..., at: ... }` depois de revisar.

[^karpathy]: Andrej Karpathy, LLM Wiki (gist)
[^okf]: Open Knowledge Format (repositório e especificação)

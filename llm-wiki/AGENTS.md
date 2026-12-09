# AGENTS.md: esquema da LLM Wiki dos labs de BD II

Você mantém a wiki em `wiki/` (bundle OKF 0.2) a partir das fontes em `raw/`. Escreva em português do Brasil.

## Camadas
1. `raw/`: fontes imutáveis. Nunca edite.
2. `wiki/`: páginas Markdown que você escreve e mantém.
3. Este arquivo: as regras.

## Convenções de página
* Um conceito por arquivo, em `kebab-case`, dentro de `labs/`, `concepts/`, `technologies/`, `projects/` ou `references/`.
* Frontmatter obrigatório: `type` (um dos listados em `wiki/references/types.md`). Sempre preencha também `title`, `description`, `tags`, `status` e `generated: { by: <agente>/<versão>, at: <ISO 8601 com Z> }`.
* Cite as fontes em `sources` (com `id`) e use notas de rodapé `[^id]` nas afirmações.
* Links entre páginas: caminho a partir da raiz do bundle, ex.: `/concepts/rls.md`. Explique a relação na frase ao redor do link.
* `index.md` (sem frontmatter, exceto o da raiz com `okf_version`) lista cada pasta; `log.md` registra mudanças, mais recente primeiro, com títulos de data `YYYY-MM-DD`.
* Não use `index.md` nem `log.md` como nome de conceito.
* Nunca escreva `verified` com `human:`: só uma pessoa confirma o conteúdo.
* Não invente resultados de testes: registre apenas o que consta nas fontes.

## Operações
* **Ingest:** ao entrar uma fonte nova em `raw/`, leia, crie ou atualize as páginas afetadas (labs, conceitos, tecnologias), ajuste os links, atualize `index.md` e acrescente uma entrada em `log.md`.
* **Query:** responda a perguntas lendo primeiro `wiki/index.md` e depois as páginas relevantes; se a resposta for valiosa, salve-a como página nova.
* **Lint:** rode `python llm-wiki/scripts/okf_lint.py` (a partir da raiz do repositório) ou `python scripts/okf_lint.py` (de dentro de `llm-wiki/`). Corrija frontmatter inválido, nomes reservados, datas do log fora do formato; revise links quebrados, páginas órfãs, conteúdo `draft` e contradições entre páginas.

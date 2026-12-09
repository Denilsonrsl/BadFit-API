# LLM Wiki dos laboratórios de Banco de Dados II

Wiki mantida por LLM (ideia de Andrej Karpathy) no formato **OKF 0.2** (Open Knowledge Format), com o conhecimento tratado nos laboratórios da disciplina Banco de Dados II (TEC.1992, IFPB), a partir do projeto BadFit API (https://github.com/Denilsonrsl/BadFit-API).

**Autores:** Pedro Henrik e Denilson Rodrigues &nbsp;|&nbsp; **Professor:** Hugo Feitosa de Figueirêdo

```text
llm-wiki/            (pasta dentro do repositório BadFit-API)
├── AGENTS.md           esquema: regras para o LLM (convenções e operações)
├── raw/                fontes brutas, imutáveis
├── wiki/               bundle OKF 0.2 (index.md, log.md e páginas)
│   ├── labs/           6 laboratórios
│   ├── concepts/       10 conceitos teóricos
│   ├── technologies/   3 tecnologias
│   ├── projects/       o projeto BadFit API
│   └── references/     tipos usados e nota sobre LLM Wiki e OKF
└── scripts/okf_lint.py verificador de conformidade
```

## Como usar
* **Ler:** comece por `wiki/index.md` e siga os links.
* **Verificar:** `python scripts/okf_lint.py`
* **Atualizar (ingest):** coloque a nova fonte em `raw/`, peça ao agente para seguir o `AGENTS.md` e rode o lint.

Esta pasta faz parte do repositório do projeto (código, scripts SQL e documentação ficam no mesmo repo). O conteúdo foi gerado por LLM a partir das fontes e ainda não tem `verified` humano.

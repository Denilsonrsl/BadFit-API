#!/usr/bin/env python3
"""Verificador simples de conformidade OKF 0.2 para o bundle em ../wiki."""
import os, re, sys
import yaml

BUNDLE = os.path.join(os.path.dirname(__file__), "..", "wiki")
RESERVED = {"index.md", "log.md"}
errors, warnings = [], []
ids = set()

def concept_files():
    for d, _, fs in os.walk(BUNDLE):
        for f in fs:
            if f.endswith(".md"):
                yield os.path.join(d, f)

for p in concept_files():
    rel = os.path.relpath(p, BUNDLE).replace(os.sep, "/")
    ids.add("/" + rel)
    name = os.path.basename(p)
    text = open(p, encoding="utf-8").read()
    if name == "log.md":
        for h in re.findall(r"^## (.+)$", text, flags=re.M):
            if not re.fullmatch(r"\d{4}-\d{2}-\d{2}", h.strip()):
                errors.append(f"{rel}: título de data fora de YYYY-MM-DD: {h}")
        continue
    if name == "index.md":
        continue
    m = re.match(r"^---\n(.*?)\n---\n", text, flags=re.S)
    if not m:
        errors.append(f"{rel}: sem frontmatter"); continue
    try:
        fm = yaml.safe_load(m.group(1)) or {}
    except yaml.YAMLError as e:
        errors.append(f"{rel}: frontmatter inválido ({e})"); continue
    if not str(fm.get("type", "")).strip():
        errors.append(f"{rel}: campo type ausente ou vazio")
    for k in ("title", "description", "tags"):
        if k not in fm:
            warnings.append(f"{rel}: falta o campo recomendado {k}")
    for m2 in re.finditer(r"\bat: (\S+?)[ },]", m.group(1) + " "):
        if not re.search(r"(Z|[+-]\d{2}:\d{2})$", m2.group(1)):
            errors.append(f"{rel}: timestamp sem fuso: {m2.group(1)}")
    if fm.get("status") == "draft":
        warnings.append(f"{rel}: status draft")

for p in concept_files():
    rel = os.path.relpath(p, BUNDLE).replace(os.sep, "/")
    for target in re.findall(r"\]\((/[^)#\s]+\.md)\)", open(p, encoding="utf-8").read()):
        if target not in ids:
            warnings.append(f"{rel}: link quebrado {target}")

for w_ in warnings: print("AVISO:", w_)
for e in errors: print("ERRO: ", e)
n = len(ids)
print(f"{n} arquivos .md verificados; {len(errors)} erros, {len(warnings)} avisos.")
sys.exit(1 if errors else 0)

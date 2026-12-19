# Capítulo 10 — Segurança

Leitura OWASP Top 10 para LLM. A seção 10.1 (model evaluation) **não** cria projeto novo: o código vive em `capitulos/08-rag/springai-vendotudo`.

## Teste

```bash
cd ../08-rag/springai-vendotudo
export JAVA_HOME=/opt/homebrew/opt/openjdk@25
export PATH="$JAVA_HOME/bin:$PATH"
./mvnw -Dtest=RAGVendedorEvaluationTest test
```

## Evidência

16 de dezembro de 2026. `RAGVendedorEvaluationTest`: **4/4 OK** (Failures: 0, Errors: 0).

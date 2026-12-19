# springai-vendotudo

Capítulos 8 e 10. RAG com Ollama (`llama3.2` + `mxbai-embed-large`), SimpleVectorStore, PgVector e tooling. A avaliação de modelo (10.1) é o teste `RAGVendedorEvaluationTest`.

Pacote `com.boaglio.springai.vendotudo`.

## O que precisa estar no ar

- Java 25 em `/opt/homebrew/opt/openjdk@25`
- Docker (Postgres + pgvector)
- Ollama com:

```bash
ollama pull llama3.2
ollama pull mxbai-embed-large
```

## Como rodar

```bash
export JAVA_HOME=/opt/homebrew/opt/openjdk@25
export PATH="$JAVA_HOME/bin:$PATH"
./mvnw spring-boot:run
```

Sobe em `http://localhost:16000`. O Spring sobe o `docker-compose.yaml` (`pgvector/pgvector:pg17`, container `vendotudo_vectordb` na porta 5432).

O `main` é `static void main` (exigência do Boot 3.5.11).

## Ajustes locais em relação ao PDF

- `spring.ai.vectorstore.pgvector.dimensions: 1024` — o PDF cita 1536; o `mxbai-embed-large` é 1024.
- `filmes-anos80.txt` com **400 linhas** na primeira carga (o completo do livro tem ~56k e demora dezenas de minutos). O arquivo completo fica em `filmes-anos80.completo.txt` (gitignore).

## Rotas principais

| Rota | O que faz |
| --- | --- |
| `/api/ano` | Ano atual sem tool (o modelo pode errar). |
| `/api/ano-com-tooling` | Ano atual via `@Tool` (`DateTools`). |
| `/api/vendedor/{usuario}` | Vendedor com catálogo no system prompt. |
| `/api/rag/vendedor/{usuario}` | Vendedor RAG + memória + tool de comprador. |
| `/api/rag/vendedor-debug` | Chunks do vector store (meus filmes). |
| `/api/rag/todos-filmes-anos80` | RAG no PgVector. |
| `/api/rag/top100-filmes` | RAG no PDF IMDb (anos 80). |

## Evidência (Cap. 8)

16 de dezembro de 2026. Java 25.0.5.1, Boot 3.5.11, Spring AI 1.1.1.

- Health `UP`.
- `/api/ano` → modelo respondeu 2023 (sem tool).
- `/api/ano-com-tooling` → **2026** (tool).
- `/api/rag/vendedor-debug?pergunta=Blade Runner` → `["Blade Runner", ...]`.
- Off-topic / catálogo: modelo recusa ou redireciona para venda de DVDs.
- 404 tratado com mensagem e sem stack trace.

## Cap. 10 — avaliação

```bash
./mvnw -Dtest=RAGVendedorEvaluationTest test
```

Resultado nesta máquina: **Tests run: 4, Failures: 0, Errors: 0** (~342 s). Cobre filme fora do catálogo, off-topic, preço US$5 e coleta de contato após intenção de compra.

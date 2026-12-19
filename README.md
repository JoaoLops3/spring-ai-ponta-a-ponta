# Spring AI — prática do livro

Workspace para acompanhar *Spring AI: Construindo aplicações de IA generativa de ponta a ponta* (Fernando Boaglio, Casa do Código).

O PDF fica em `livro base/`. Cada capítulo tem a própria pasta em `capitulos/`. Projeto de um capítulo não entra na pasta de outro.

O código do autor está em [boaglio/springai-casadocodigo](https://github.com/boaglio/springai-casadocodigo). A partir do capítulo 5, o nome da pasta é o mesmo do repositório. No capítulo 3, os três programas ficam em pastas separadas; no GitHub do autor eles estão juntos em `treinamento`.

Baseline do livro: Java 25, Maven, Spring Boot 3.x, Spring AI 1.x.

Chave de API (OpenAI, Groq e similares) entra em `.env` do projeto, nunca no código. Esse arquivo já está no `.gitignore`.

## Onde você está

Leitura e código: capítulos 1 a 11.

| Cap. | Status |
| --- | --- |
| 1–4 | Leitura / Ollama / programas do cap. 3 |
| 5 | Comedy club Ollama `phi3` (11000) OK |
| 6 | Tradutor + TwinGPT OK |
| 7 | Groq OK; OpenAI sem crédito na conta |
| 8 | RAG `vendotudo` (16000) OK |
| 9 | Cinema MCP (20000) + cliente (17000) OK |
| 10 | `RAGVendedorEvaluationTest` 4/4 OK |
| 11 | Conclusão (sem projeto) |

## Mapa

| Cap. | Pasta | O que tem |
| --- | --- | --- |
| 1 | `01-introducao` | Leitura. Sem projeto. |
| 2 | `02-conceitos-do-spring-ai` | Leitura. Sem projeto. |
| 3 | `03-aprofundando-se-na-ia` | Três programas Java. |
| 4 | `04-ollama` | Ollama e `llama3.2`. |
| 5 | `05-primeira-aplicacao/springai-comedyclub` | API de piadas com `phi3`. |
| 6 | `06-melhores-prompts/springai-totaltranslator` | Tradutor + memória Postgres. |
| 6.1 | `06-melhores-prompts/springai-twingpt` | Dois modelos. |
| 7 | `07-openai/springai-comedyclub-openai` | Multimídia OpenAI (falta crédito). |
| 7 | `07-openai/springai-comedyclub-groq` | Chat Groq OK. |
| 8 | `08-rag/springai-vendotudo` | RAG + tooling. |
| 9 | `09-tooling/springai-comedyclub-mcp` | Cliente MCP (porta 17000). |
| 9.1 | `09-tooling/springai-cinema` | Servidor MCP (20000). |
| 10 | `10-seguranca` | Avaliação no `vendotudo`. |
| 11 | `11-conclusao` | Fechamento. Sem projeto. |

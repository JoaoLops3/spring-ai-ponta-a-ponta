# Spring AI — prática do livro

Workspace para acompanhar *Spring AI: Construindo aplicações de IA generativa de ponta a ponta* (Fernando Boaglio, Casa do Código).

O PDF fica em `livro base/`. Cada capítulo tem a própria pasta em `capitulos/`. Projeto de um capítulo não entra na pasta de outro.

O código do autor está em [boaglio/springai-casadocodigo](https://github.com/boaglio/springai-casadocodigo). A partir do capítulo 5, o nome da pasta é o mesmo do repositório. No capítulo 3, os três programas ficam em pastas separadas; no GitHub do autor eles estão juntos em `treinamento`.

Baseline do livro: Java 25, Maven, Spring Boot 3.x, Spring AI 1.x.

Chave de API (OpenAI, Groq e similares) entra em `.env` do projeto, nunca no código. Esse arquivo já está no `.gitignore`.

## Onde você está

Leitura feita: capítulos 1 a 6.

Código do capítulo 3: os três programas em `capitulos/03-aprofundando-se-na-ia/`.

Capítulo 4: Ollama instalado e `llama3.2` testado no chat. A evidência está em `capitulos/04-ollama/README.md`.

Capítulo 5: `springai-comedyclub` sobe com o `phi3` na porta 11000. O resultado das chamadas está em `capitulos/05-primeira-aplicacao/README.md`.

Capítulo 6: tradutor na porta 12000 e dois modelos na porta 13000. O resultado está em `capitulos/06-melhores-prompts/README.md`.

## Mapa

| Cap. | Pasta | O que tem |
| --- | --- | --- |
| 1 | `01-introducao` | Leitura. Sem projeto. |
| 2 | `02-conceitos-do-spring-ai` | Leitura. Conceitos usados no resto do livro. Sem projeto. |
| 3 | `03-aprofundando-se-na-ia` | Três programas Java. Mapa, execução e resultados no README do capítulo. |
| 4 | `04-ollama` | Ollama e `llama3.2`. Sem projeto Java. Evidência do chat no README. |
| 5 | `05-primeira-aplicacao/springai-comedyclub` | API de piadas com Spring AI e `phi3`. Como rodar e o resultado estão no README. |
| 6 | `06-melhores-prompts/springai-totaltranslator` | Tradutor com ordem de sistema, proteção de assunto e memória no Postgres. |
| 6.1 | `06-melhores-prompts/springai-twingpt` | `phi3` e `ministral-3:3b` na mesma aplicação. |
| 7 | `07-openai/springai-comedyclub-openai` | Multimídia com OpenAI. |
| 7 | `07-openai/springai-comedyclub-groq` | Chat com Groq. |
| 8 | `08-rag/springai-vendotudo` | RAG. |
| 9 | `09-tooling/springai-comedyclub-mcp` | Cliente MCP. |
| 9.1 | `09-tooling/springai-cinema` | Servidor MCP. |
| 10 | `10-seguranca` | Segurança e avaliação de modelo. O código novo entra no `springai-vendotudo`, não num projeto à parte. |
| 11 | `11-conclusao` | Fechamento. Sem projeto. |

## Como a gente trabalha daqui pra frente

Um capítulo por vez. A pasta do capítulo só recebe código quando você chegar nele. Quando o capítulo estiver rodando (sucesso, borda e falha), a gente marca aqui e segue.

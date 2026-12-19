# Capítulo 7 — OpenAI

Dois projetos. Os dois precisam de chave em `.env`, nunca no código.

| Pasta | Porta | O que é |
| --- | --- | --- |
| [springai-comedyclub-openai](springai-comedyclub-openai/README.md) | 14000 | Comedy club com OpenAI: chat, imagem e áudio. |
| [springai-comedyclub-groq](springai-comedyclub-groq/README.md) | 15000 | Comedy club de chat via API do Groq (compatível OpenAI). |

## O que foi testado

16 de dezembro de 2026. Java 25.0.5.1, Spring Boot 3.5.11, Spring AI 1.1.1.

`springai-comedyclub-openai` compilou e subiu em `http://localhost:14000`. Health `UP`. Rota inexistente → HTTP 404. As rotas de chat, imagem e áudio chegaram na OpenAI e voltaram `credit_balance_exhausted` (sem crédito em Billing).

`springai-comedyclub-groq` subiu em `http://localhost:15000` com `openai/gpt-oss-120b`. Piada, stream, lista estruturada e health com HTTP 200. Detalhe em [springai-comedyclub-groq/README.md](springai-comedyclub-groq/README.md).

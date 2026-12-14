# Capítulo 5 — Primeira aplicação com Spring AI

Primeira aplicação Spring Boot do livro. O Spring AI chama o Ollama e devolve piada de tecnologia.

O projeto está em [springai-comedyclub](springai-comedyclub/README.md). O nome da pasta é o mesmo do repositório do autor.

## O que o capítulo mostra

| Pedido | O que muda |
| --- | --- |
| `/api/nova-piada-tech1` | `prompt(...).call().content()` devolve só o texto. |
| `/api/nova-piada-tech2` | O pedido vai em inglês e pede a piada em português. |
| `/api/nova-piada-tech3` | `chatResponse()` devolve modelo e contagem de tokens. |
| `/api/nova-piada-tech4` | `stream()` manda o texto em partes. O pedido pede a piada três vezes. |
| `/api/nova-piada-tech-com-log` | `SimpleLoggerAdvisor` grava pedido e resposta no log, em DEBUG. |
| `/api/lista-piadas` | `entity(...)` tenta ler uma `List<Piada>`. O `phi3` pode devolver JSON inválido. O capítulo 6 trata esse caso. |

## Como foi testado

14 de dezembro de 2026. Java 25.0.5.1, Spring Boot 3.5.11, Spring AI 1.1.1, Ollama com `phi3` (2,2 GB). A aplicação subiu na porta 11000.

Saúde: `GET /actuator/health` respondeu `{"status":"UP"}`.

Rota inexistente: `GET /api/nao-existe` respondeu 404 com a mensagem, sem stack trace.

As quatro piadas, o log e a lista quebrada estão no README do projeto. Outra execução conta outra piada.

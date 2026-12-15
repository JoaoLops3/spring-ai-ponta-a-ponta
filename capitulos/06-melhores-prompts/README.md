# Capítulo 6 — Melhores prompts

Dois projetos. O primeiro controla a resposta com ordem de sistema, proteção de assunto e memória. O segundo coloca dois modelos na mesma aplicação.

| Pasta | Seção | O que faz |
| --- | --- | --- |
| [springai-totaltranslator](springai-totaltranslator/README.md) | 6 | Tradutor na porta 12000, com `ministral-3:3b` e memória no Postgres. |
| [springai-twingpt](springai-twingpt/README.md) | 6.1 | A mesma pergunta nos dois modelos, na porta 13000. |

O capítulo 5 deixou o JSON inválido das piadas para uma ordem de sistema. Essa ordem entra aqui, no tradutor.

## O que foi testado

15 de dezembro de 2026. Java 25.0.5.1, Spring Boot 3.5.11, Spring AI 1.1.1. Ollama com `ministral-3:3b` (3,0 GB) e `phi3`. Postgres 16 no container `total_translator_db`.

Tradução de `Meu nome é Fernando`: inglês `My name is Fernando`, espanhol `Mi nombre es Fernando`. A ajuda sem ordem respondeu que a capital de Portugal é Lisboa. Com a ordem, devolveu `Desculpe, a ajuda é apenas sobre traduções`. A memória em RAM lembrou o nome Fer e não gravou linha no banco. A memória JDBC gravou o usuário `boaglio` na tabela `spring_ai_chat_memory`.

No TwinGPT, o `phi3` (temperatura 0,3) respondeu em um parágrafo. O `ministral-3` (temperatura 0,9) respondeu em seções, bem mais longo.

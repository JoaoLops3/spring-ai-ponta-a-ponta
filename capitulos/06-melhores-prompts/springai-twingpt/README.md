# springai-twingpt

A mesma pergunta em dois modelos. O `phi3` fica com temperatura 0,3. O `ministral-3:3b` fica com 0,9. A porta é 13000.

Pacote `com.boaglio.springai.twingpt`. Os modelos são escolhidos no código, em `MultiOllamaConfig`, com `@Qualifier` no `TwinChatService`.

## O que precisa estar no ar

- Java 25 em `/opt/homebrew/opt/openjdk@25`
- Ollama com `phi3` e `ministral-3:3b`

## Como rodar

```bash
export JAVA_HOME=/opt/homebrew/opt/openjdk@25
export PATH="$JAVA_HOME/bin:$PATH"
./mvnw spring-boot:run
```

O Swagger abre em `http://localhost:13000/`.

O `main` é `static void main`, pelo mesmo motivo do tradutor: o plugin do Spring Boot 3.5.11 procura um `main` estático.

O bean do `phi3` é `@Primary` porque o starter do Spring AI monta um `ChatClient.Builder` e precisa de um `ChatModel` padrão. As rotas desta aplicação escolhem o modelo pelo nome.

## Rotas

| Rota | Modelo | Temperatura |
| --- | --- | --- |
| `/api/how-to-phi3` | `phi3` | 0,3 |
| `/api/how-to-ministral3` | `ministral-3:3b` | 0,9 |

As duas recebem `Explain in Portuguese how to ride a bike`.

## Evidência

Teste manual no Swagger, em 15 de dezembro de 2026. A rota não tem parâmetro.

### GET /api/how-to-phi3

![Swagger da rota how-to-phi3, sem parâmetros.](teste-how-to-phi3-pedido.png)

Resposta HTTP 200, em 12805 ms. Uma lista de 10 passos, de sentar na bicicleta até desmontar.

![Resposta 200 do phi3, com a lista de passos.](teste-how-to-phi3-resposta.png)

### GET /api/how-to-ministral3

![Swagger da rota how-to-ministral3, sem parâmetros.](teste-how-to-ministral3-pedido.png)

Resposta HTTP 200, em 26361 ms. O corpo tem 2301 bytes e abre em seções: preparação, ensaio e o começo da pedalada.

![Primeira parte da resposta 200 do ministral-3.](teste-how-to-ministral3-resposta.png)

A segunda parte do mesmo corpo segue com segurança, controles da bicicleta e uma pergunta no final.

![Segunda parte do corpo da resposta do ministral-3.](teste-how-to-ministral3-resposta-2.png)

## Resultado desta execução

15 de dezembro de 2026.

`GET /api/how-to-phi3` — HTTP 200, 9,8 s. Um parágrafo, do assento até a curva.

`GET /api/how-to-ministral3` — HTTP 200, 25,3 s. Seções numeradas, dicas e um fechamento pedindo se há dúvida. A resposta criativa saiu bem mais longa.

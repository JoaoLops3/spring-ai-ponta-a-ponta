# springai-comedyclub

API de piadas de tecnologia. O `ChatClient` do Spring AI fala com o modelo `phi3` no Ollama.

Pacote `com.boaglio.springai.comedyclub`, igual ao do livro, para o código bater com o PDF.

## O que precisa estar no ar

- Java 25. Nesta máquina: `/opt/homebrew/opt/openjdk@25`.
- Ollama escutando em `127.0.0.1:11434`.
- Modelo `phi3`. Nesta máquina ele já está baixado (`phi3:latest`, 2,2 GB).

```bash
ollama pull phi3
```

## Como rodar

Na pasta deste projeto:

```bash
export JAVA_HOME=/opt/homebrew/opt/openjdk@25
export PATH="$JAVA_HOME/bin:$PATH"
./mvnw spring-boot:run
```

O `./mvnw` baixa o Maven 3.9.11 na primeira vez. A aplicação sobe em `http://localhost:11000`. O Swagger abre na raiz: `http://localhost:11000/`.

O `main` do projeto é `static void main`. O plugin do Spring Boot 3.5.11 só encontra a classe principal quando o `main` é estático. No PDF, essa palavra não está no trecho.

## Configuração

`src/main/resources/application.yaml`:

- modelo `phi3`
- porta `11000`
- log do advisor em `DEBUG`
- erro HTTP com mensagem e sem stack trace

## Resultado desta execução

14 de dezembro de 2026. Cada chamada gera um texto novo.

### Texto simples

`GET /api/nova-piada-tech1` — HTTP 200, 8,9 s. Pedido em português: `Conte uma piada de tecnologia`.

```text
Por que o computador entrou em uma carreira musical?

Because ele sabe como tocar, mas foi demitido por ter desligado!
```

### Pedido em inglês

`GET /api/nova-piada-tech2` — HTTP 200, 5,0 s. Pedido: `Write a tech joke in Portuguese`.

```text
Por que o computador nunca perdeu?

Because it always has a "back-up" plan!
```

O modelo ainda mistura inglês. O capítulo usa o inglês porque o treino do modelo é mais forte nesse idioma. A resposta continua instável.

### Resposta completa

`GET /api/nova-piada-tech3` — HTTP 200, 4,2 s. O corpo é um `ChatResponse`.

- `metadata.model`: `phi3`
- `usage.promptTokens`: 17
- `usage.completionTokens`: 133
- `usage.totalTokens`: 150

O texto da piada veio em `results[0].output.text` (programadores, Python e C).

### Texto em partes

`GET /api/nova-piada-tech4` — HTTP 200, 16,7 s. `stream().content()` devolve `Flux<String>`. O pedido pede a mesma piada três vezes. Nesta chamada chegaram três piadas (jogo de tiro, telefone Xiaomi, motor de grama) e, em seguida, a repetição das três.

### Log do advisor

`GET /api/nova-piada-tech-com-log` — HTTP 200, 3,0 s. No log da aplicação, em DEBUG:

```text
request: Request: UserMessage{content='Write a short tech joke in Portuguese', ...}
response: Response: [Generation[assistantMessage=AssistantMessage [..., textContent=
Por que o computador nunca usa roupa própida?
...
```

### Lista estruturada

`GET /api/lista-piadas` — HTTP 500, 5,5 s. O `entity(...)` espera um JSON de `List<Piada>`, com a chave `piada`. O `phi3` devolveu um item inválido no meio da lista:

```text
{
 endDate: "2020-12-31",
 startDate: "2020-01-01"
}
```

O Jackson parou em `Unexpected character ('e' ... was expecting double-quote to start field name`. A mensagem foi para o cliente. O stack trace ficou só no log. O capítulo 6 trata esse JSON.

### Rota que não existe

`GET /api/nao-existe` — HTTP 404.

```json
{"status":404,"error":"Not Found","message":"No static resource api/nao-existe.","path":"/api/nao-existe"}
```

`GET /actuator/health` — HTTP 200, `{"status":"UP"}`.

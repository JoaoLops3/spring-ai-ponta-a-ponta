# springai-comedyclub-groq

Capítulo 7. Mesmas APIs de piadas do comedy club, apontando o starter OpenAI para a API compatível do Groq.

Pacote `com.boaglio.springai.comedyclub`. No `pom.xml` e no `application.yaml` o nome do artefato/aplicação segue o livro: `comedyclub-croq`.

## O que precisa estar no ar

- Java 25. Nesta máquina: `/opt/homebrew/opt/openjdk@25`.
- Conta Groq e uma API Key em https://console.groq.com.
- Arquivo `.env` com a chave (nunca no código nem no Git).

```bash
cp .env.example .env
# edite .env e coloque GROQ_API_KEY=...
```

## Como rodar

Na pasta deste projeto:

```bash
set -a
. ./.env
set +a
export JAVA_HOME=/opt/homebrew/opt/openjdk@25
export PATH="$JAVA_HOME/bin:$PATH"
./mvnw spring-boot:run
```

A aplicação sobe em `http://localhost:15000`. O Swagger abre na raiz: `http://localhost:15000/`.

O `main` é `static void main`. O plugin do Spring Boot 3.5.11 só acha a classe principal com `main` estático.

## Configuração

`src/main/resources/application.yaml`:

- mesma dependência `spring-ai-starter-model-openai`
- `base-url: https://api.groq.com/openai`
- chave via `${GROQ_API_KEY}`
- modelo `openai/gpt-oss-120b` (como no livro)
- porta `15000`
- log do advisor em `DEBUG`
- erro HTTP com mensagem e sem stack trace

## Rotas

As mesmas de chat do comedy club (`/api/nova-piada-tech*`, `/api/lista-piadas`, `/api/nova-piada-tech-com-log`). Sem multimídia: imagem e áudio ficam no projeto OpenAI.

## Evidência

16 de dezembro de 2026. Java 25.0.5.1, Spring Boot 3.5.11, Spring AI 1.1.1. Modelo `openai/gpt-oss-120b` via Groq.

### Texto simples

`GET /api/nova-piada-tech1` — HTTP 200, 0,75 s.

```text
Por que o programador foi ao médico?
Porque ele tinha um **bug** que não conseguia *debugar*!
```

### Pedido via `.user(...)`

`GET /api/nova-piada-tech2` — HTTP 200, 0,48 s. Outra variação da mesma piada do médico/bug.

### Resposta completa

`GET /api/nova-piada-tech3` — HTTP 200, 0,50 s. Corpo `ChatResponse`.

- `metadata.model`: `openai/gpt-oss-120b`
- `usage.promptTokens`: 78
- `usage.completionTokens`: 81
- `usage.totalTokens`: 159

### Texto em partes

`GET /api/nova-piada-tech4` — HTTP 200, 1,5 s. Stream com a mesma piada repetida três vezes (programador no bar / bugs gratuitos).

### Log do advisor

`GET /api/nova-piada-tech-com-log` — HTTP 200, 0,50 s. No log da aplicação, em DEBUG:

```text
request: Request: UserMessage{content='Write a short tech joke in Portuguese', ...}
response: Response: [Generation[assistantMessage=AssistantMessage [..., textContent=
Por que o programador foi ao médico?
...
```

### Lista estruturada

`GET /api/lista-piadas` — HTTP 200, 1,05 s. Quatro itens `{"piada":"..."}` válidos.

### Rota que não existe

`GET /api/nao-existe` — HTTP 404.

```json
{"status":404,"error":"Not Found","message":"No static resource api/nao-existe.","path":"/api/nao-existe"}
```

`GET /actuator/health` — HTTP 200, `{"status":"UP"}`.

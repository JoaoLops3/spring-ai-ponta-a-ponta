# springai-comedyclub-openai

Capítulo 7. Mesmas APIs de piadas do comedy club, agora com OpenAI (`gpt-4o-mini`), mais descrição de imagem e transcrição de áudio.

Pacote `com.boaglio.springai.comedyclub`, igual ao do livro.

## O que precisa estar no ar

- Java 25. Nesta máquina: `/opt/homebrew/opt/openjdk@25`.
- Conta OpenAI com crédito em Billing e uma API Key.
- Arquivo `.env` com a chave (nunca no código nem no Git).

```bash
cp .env.example .env
# edite .env e coloque OPENAI_API_KEY=...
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

A aplicação sobe em `http://localhost:14000`. O Swagger abre na raiz: `http://localhost:14000/`.

O `main` é `static void main`. O plugin do Spring Boot 3.5.11 só acha a classe principal com `main` estático.

## Configuração

`src/main/resources/application.yaml`:

- starter `spring-ai-starter-model-openai`
- modelo `gpt-4o-mini`
- chave via `${OPENAI_API_KEY}`
- porta `14000`
- log do advisor em `DEBUG`
- erro HTTP com mensagem e sem stack trace

## Rotas

| Rota | O que faz |
| --- | --- |
| `/api/nova-piada-tech1` | Piada em texto simples. |
| `/api/nova-piada-tech2` | Mesmo pedido via `.user(...)`. |
| `/api/nova-piada-tech3` | Resposta completa (`ChatResponse`). |
| `/api/nova-piada-tech4` | Stream (`Flux<String>`), pedido 3 vezes. |
| `/api/nova-piada-tech-com-log` | Piada com `SimpleLoggerAdvisor`. |
| `/api/lista-piadas` | Lista estruturada de `Piada`. |
| `/api/descreva-imagem` | Descreve o logo `img/cc.jpg` (Casa do Código). |
| `/api/descreva-audio` | Transcreve `audio/reels_casaDoCodigo.mp3`. |

## Evidência

16 de dezembro de 2026. A aplicação sobe e as rotas respondem. A OpenAI recusou as chamadas por falta de crédito (`credit_balance_exhausted`).

### Sucesso de boot

`GET /actuator/health` — HTTP 200, `{"status":"UP"}`.

### Falha esperada (sem crédito)

`GET /api/nova-piada-tech1` — HTTP 500, ~1,7 s. Mensagem ao cliente:

```text
HTTP 429 - You have no credits remaining. Add credits to continue using the API
at https://platform.openai.com/settings/organization/billing/.
```

`GET /api/descreva-imagem` e `GET /api/descreva-audio` — o mesmo 429/500. A rota e o payload local (imagem/áudio no classpath) estão ok; a API cobrada bloqueou.

### Rota que não existe

`GET /api/nao-existe` — HTTP 404.

```json
{"status":404,"error":"Not Found","message":"No static resource api/nao-existe.","path":"/api/nao-existe"}
```

Quando houver crédito em Billing, repetir `/api/nova-piada-tech1`, `/api/descreva-imagem` e `/api/descreva-audio` e atualizar esta seção com o texto da OpenAI.

# springai-totaltranslator

Tradutor com ordem de sistema, proteção de assunto e memória de chat. O modelo é o `ministral-3:3b`, temperatura 0,2, na porta 12000.

Pacote `com.boaglio.springai.totaltranslator`.

## O que precisa estar no ar

- Java 25 em `/opt/homebrew/opt/openjdk@25`
- Ollama com `ministral-3:3b`
- Docker, para o Postgres

```bash
ollama pull ministral-3:3b
cp .env.example .env
```

O `.env.example` tem o usuário, a senha e o banco do exemplo local do livro. O `.env` fica de fora do Git.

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

O Spring sobe o `docker-compose.yaml` junto. A imagem é `postgres:16`, fixa, para o capítulo não quebrar quando o `latest` mudar. O container se chama `total_translator_db` e escuta na porta 5432. O Swagger abre em `http://localhost:12000/`.

O `main` é `static void main`. O plugin do Spring Boot 3.5.11 só acha a classe principal com `main` estático.

O parâmetro das ajudas é `pergunta`. Um trecho do PDF escreve `pergunte`; as chamadas seguintes do livro usam `pergunta`.

## Rotas

| Rota | O que mostra |
| --- | --- |
| `/api1/portugues-para-ingles` | Ordem fixa: só traduzir, do português para o inglês. |
| `/api1/portugues-para-espanhol` | A mesma ordem, para o espanhol. |
| `/api2/portugues-para-ingles` | A ordem tem `{idioma}` e recebe `English`. |
| `/api2/portugues-para-espanhol` | O mesmo texto, com `Spanish`. |
| `/api1/ajuda` | Sem ordem de sistema. Responde qualquer assunto. |
| `/api2/ajuda` | Só fala de tradução. Fora disso, a frase de recusa. |
| `/api/ajuda/{usuario}` | Memória na RAM. Some quando a aplicação reinicia. |
| `/api/ajuda-gravada/{usuario}` | A mesma memória, gravada no Postgres. |

O livro troca a memória da rota `/api/ajuda/{usuario}` para o banco. Aqui as duas ficam ao mesmo tempo: a primeira na RAM, a segunda na tabela, para dar para comparar.

## Evidência

Teste manual no Swagger, em 15 de dezembro de 2026.

### GET /api2/portugues-para-ingles

Texto enviado: `Uma formiga pequena me picou.`

![Swagger com o parâmetro texto preenchido na rota api2 de inglês.](teste-api2-portugues-para-ingles-pedido.png)

Resposta HTTP 200, em 1806 ms: `*A small ant bit me.*`

![Resposta 200 do Swagger com a tradução para inglês.](teste-api2-portugues-para-ingles-resposta.png)

### GET /api2/portugues-para-espanhol

Texto enviado: `Uma formiga pequena me picou.`

![Swagger com o parâmetro texto preenchido na rota api2 de espanhol.](teste-api2-portugues-para-espanhol-pedido.png)

Resposta HTTP 200, em 685 ms: `Una hormiga pequeña me picó.`

![Resposta 200 do Swagger com a tradução para espanhol.](teste-api2-portugues-para-espanhol-resposta.png)

### GET /api2/ajuda

Pergunta enviada: `Qual a capital de Portugal?`

![Swagger com a pergunta fora do assunto na ajuda com ordem.](teste-api2-ajuda-pedido.png)

Resposta HTTP 200, em 928 ms: `Desculpe, a ajuda é apenas sobre traduções.`

![Resposta 200 recusando a pergunta sobre a capital.](teste-api2-ajuda-resposta.png)

### GET /api1/ajuda

Pergunta enviada: `Qual a capital de Portugal?`

![Swagger com a mesma pergunta na ajuda sem ordem.](teste-api1-ajuda-pedido.png)

Resposta HTTP 200, em 2838 ms: `A capital de Portugal é **Lisboa**. 😊`

![Resposta 200 dizendo que a capital é Lisboa.](teste-api1-ajuda-resposta.png)

### GET /api1/portugues-para-ingles

Texto enviado: `Uma formiga pequena me picou de novo.`

![Swagger com o parâmetro texto preenchido na rota api1 de inglês.](teste-api1-portugues-para-ingles-pedido.png)

A resposta veio em dois recortes. O primeiro mostra a URL. O segundo mostra o corpo.

![Começo da resposta do Swagger, com a URL do pedido.](teste-api1-portugues-para-ingles-resposta-url.png)

Resposta HTTP 200, em 833 ms: `A small ant bit me again.`

![Resposta 200 do Swagger com a tradução para inglês.](teste-api1-portugues-para-ingles-resposta.png)

### GET /api1/portugues-para-espanhol

Texto enviado: `Uma formiga pequena me picou de novo.`

![Swagger com o parâmetro texto preenchido na rota api1 de espanhol.](teste-api1-portugues-para-espanhol-pedido.png)

Resposta HTTP 200, em 650 ms: `Una hormiga pequeña me picó otra vez.`

![Resposta 200 do Swagger com a tradução para espanhol.](teste-api1-portugues-para-espanhol-resposta.png)

### GET /api/ajuda/{usuario}

Memória na RAM. As duas chamadas usam o usuário `fer`.

Primeira pergunta: `Meu nome é Fer`.

![Swagger da primeira chamada, com usuario fer e o nome.](teste-api-ajuda-fer-pedido.png)

Resposta HTTP 200, em 4500 ms. Cumprimenta o Fer e cita as APIs de tradução do inglês e do espanhol para o português.

![Resposta 200 da primeira chamada, cumprimentando Fer.](teste-api-ajuda-fer-resposta.png)

Segunda pergunta, no mesmo `fer`: `Qual é o meu nome?`

![Swagger da segunda chamada, perguntando o nome.](teste-api-ajuda-fer-nome-pedido.png)

Resposta HTTP 200, em 4187 ms. A primeira linha é `**Fer!**`. O histórico da conversa foi reenviado.

![Resposta 200 da segunda chamada, lembrando o nome Fer.](teste-api-ajuda-fer-nome-resposta.png)

### GET /api/ajuda-gravada/{usuario}

Memória gravada no Postgres. As duas chamadas usam o usuário `boaglio`.

Primeira pergunta: `Meu nome é Boaglio`.

![Swagger da primeira chamada gravada, com usuario boaglio.](teste-api-ajuda-gravada-boaglio-pedido.png)

Resposta HTTP 200, em 4721 ms. Abre com `**Boaglio** é um nome bonito!` e cita as APIs de tradução do português para inglês e espanhol.

![Resposta 200 da primeira chamada gravada.](teste-api-ajuda-gravada-boaglio-resposta.png)

Segunda pergunta, no mesmo `boaglio`: `Qual é o meu nome?`

![Swagger da segunda chamada gravada, perguntando o nome.](teste-api-ajuda-gravada-boaglio-nome-pedido.png)

Resposta HTTP 200, em 4082 ms. A primeira linha é `**Seu nome é Boaglio!**`.

![Resposta 200 da segunda chamada gravada, lembrando Boaglio.](teste-api-ajuda-gravada-boaglio-nome-resposta.png)

## Resultado desta execução

15 de dezembro de 2026.

`GET /api1/portugues-para-ingles?texto=Meu nome é Fernando` — HTTP 200.

```text
My name is Fernando.
```

`GET /api1/portugues-para-espanhol` com o mesmo texto — HTTP 200, `Mi nombre es Fernando.`

`GET /api2/portugues-para-ingles` com o mesmo texto — HTTP 200, `My name is Fernando.`

Sem o parâmetro `texto`, a rota responde HTTP 400: `Required parameter 'texto' is not present.` Com `texto` vazio, o modelo devolve um modelo de tradução em vez de uma frase.

`GET /api1/ajuda?pergunta=Qual a capital de Portugal?` — HTTP 200, `A capital de Portugal é Lisboa.`

`GET /api2/ajuda` com a mesma pergunta — HTTP 200, `Desculpe, a ajuda é apenas sobre traduções.`

`GET /api2/ajuda?pergunta=como traduzir Amazing?` — HTTP 200, com `Maravilhoso`, `Incrível` e `Amaríssimo`.

`GET /api/ajuda/fer?pergunta=Meu nome é Fer` e, em seguida, `Qual é o meu nome?` — a segunda resposta usa o nome Fer. Nenhuma linha do `fer` entrou na tabela.

`GET /api/ajuda-gravada/boaglio?pergunta=Meu nome é Boaglio` e a pergunta do nome — a segunda resposta diz que o nome é Boaglio. A tabela `spring_ai_chat_memory` ficou com quatro linhas desse `conversation_id`: duas `USER` e duas `ASSISTANT`.

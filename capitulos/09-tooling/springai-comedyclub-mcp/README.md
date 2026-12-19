# springai-comedyclub-mcp

Capítulo 9. Cliente MCP: comedy club + tools do `springai-cinema` via SSE.

## O que precisa estar no ar

- Ollama com `ministral-3:3b`
- `springai-cinema` em `http://localhost:20000`

## Como rodar

```bash
export JAVA_HOME=/opt/homebrew/opt/openjdk@25
export PATH="$JAVA_HOME/bin:$PATH"
./mvnw spring-boot:run
```

`http://localhost:17000` (no PDF é 11000; aqui evita choque com o cap. 5).

## Evidência

16 de dezembro de 2026. Cliente conectou ao servidor (`Implementation[name=springai-mcp-cinema]`).

- `GET /api/famoso/Batman` → true / famoso (~9 s)
- `GET /api/famoso/FilmeInventadoXYZ` → false
- `GET /api/preco/Batman` → US$10 (famoso)
- `GET /api/nova-piada-tech1` → HTTP 200

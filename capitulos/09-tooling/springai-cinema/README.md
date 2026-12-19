# springai-cinema

Capítulo 9.1. Servidor MCP (`springai-mcp-cinema`) com tool `isFamousMovie` e bilheteria em H2.

## Como rodar

```bash
export JAVA_HOME=/opt/homebrew/opt/openjdk@25
export PATH="$JAVA_HOME/bin:$PATH"
./mvnw spring-boot:run
```

`http://localhost:20000`. H2 console em `/h2`. Swagger na raiz.

## Evidência

16 de dezembro de 2026. Health `UP`. Log: `Registered tools: 1`. Rotas REST `/api/filme` e `/api/filmes` disponíveis.

# Capítulo 3 — Aprofundando-se na IA

Três programas Java, na ordem do capítulo. Nenhum usa Spring, Maven ou variável de ambiente. Cada um mostra um passo do treino de um modelo, do sorteio puro até a previsão da próxima letra.

O livro pede Java 25, por causa de `void main()` e `IO`. O OpenJDK 25.0.5.1 está em `/opt/homebrew/opt/openjdk@25`. O OpenJDK 17 foi desinstalado. No Fish, `JAVA_HOME` aponta para o 25.

```bash
JAVA=/opt/homebrew/opt/openjdk@25/bin/java
```

## Os três programas

| Ordem | Pasta | O que acontece | Resultado desta execução |
| --- | --- | --- | --- |
| 1 | [01-simulacao-leao-vs-tigre](01-simulacao-leao-vs-tigre/README.md) | 100 mil lutas no cara ou coroa. Não há peso nem correção. | Leão 50,198%, tigre 49,802%. A soma fecha 100 mil. |
| 2 | [02-mini-llm-leao-vs-tigre](02-mini-llm-leao-vs-tigre/README.md) | Softmax, erro e ajuste de peso. O alvo de cada rodada continua aleatório. | Probabilidade final: leão 49,75%, tigre 50,25%. |
| 3 | [03-mini-llm-proximo-token](03-mini-llm-proximo-token/README.md) | O texto `ABABAB` tem padrão: depois de A vem B, depois de B vem A. | Em 20 iterações, B depois de A já sai em 91,5%. Em 10 mil, chega a 100%. |

O primeiro só conta sorteio. O segundo aplica o cálculo de um modelo, mas o resultado da luta não tem regra, então continua perto de 50%. O terceiro tem uma regra fixa, e mais iterações aumentam o acerto.

## Como rodar

No terminal, a partir da pasta deste capítulo:

```bash
./rodar.sh
```

O script usa o Java 25 e roda os três programas. O terceiro sai três vezes: 20, 100 e 10.000 iterações.

Para rodar um só:

```bash
JAVA=/opt/homebrew/opt/openjdk@25/bin/java

$JAVA 01-simulacao-leao-vs-tigre/LeaoVsTigreSimulation.java
$JAVA 02-mini-llm-leao-vs-tigre/MiniLLMLeaoVsTigre.java
$JAVA 03-mini-llm-proximo-token/MiniLLM.java
$JAVA 03-mini-llm-proximo-token/MiniLLM.java 100
$JAVA 03-mini-llm-proximo-token/MiniLLM.java 10000
```

Os dois primeiros mudam os números a cada execução. O terceiro, com o mesmo número de iterações, imprime sempre a mesma previsão.

# Prever o próximo token

O texto de treino é `ABABAB`. O programa olha cada letra e a seguinte: A prevê B, B prevê A, cinco pares por iteração.

Há uma matriz 2×2 de pesos, zerada no começo. A linha 0 é o que o modelo acha que vem depois de A. A linha 1, depois de B. Cada coluna é a previsão de A ou de B.

Em cada par:

1. A letra atual escolhe a linha.
2. O softmax dessa linha vira duas probabilidades.
3. O alvo da letra seguinte vale 1, o da outra letra vale 0.
4. Cada peso da linha é corrigido com taxa 0,1: `peso = peso - 0,1 * (probabilidade - alvo)`.

No fim, o programa pergunta de novo "se entrar A, o que vem?" e "se entrar B, o que vem?", já fora do laço de treino.

Sem argumento, treina 20 vezes, que é a primeira rodada do livro. `100` e `10000` repetem as outras duas. O sorteio não entra nesse programa: a mesma quantidade de iterações produz sempre a mesma saída.

![Diagrama de fluxo do treinamento ABABAB: pesos zerados, ciclo com softmax e gradiente, teste de previsão e resumo final.](figura-3.4-treino-3.jpg)

Figura retirada do livro. Figura 3.4: Treino 3.

## Como rodar

```bash
/opt/homebrew/opt/openjdk@25/bin/java MiniLLM.java
/opt/homebrew/opt/openjdk@25/bin/java MiniLLM.java 100
/opt/homebrew/opt/openjdk@25/bin/java MiniLLM.java 10000
```

## Resultado

Execução de 9 de dezembro de 2026, OpenJDK 27.0.1.1. As três rodadas do livro:

| Iterações | Entrada A prevê B | Entrada B prevê A |
| --- | --- | --- |
| 20 | 91,5% | 87,8% |
| 100 | 98,3% | 97,4% |
| 10000 | 100,0% | 100,0% |

Saída completa:

```text
Iterações: 20 | Entrada 'A' -> Previsão 'A': 8,5% | Previsão 'B': 91,5%
Iterações: 20 | Entrada 'B' -> Previsão 'A': 87,8% | Previsão 'B': 12,2%
Iterações: 100 | Entrada 'A' -> Previsão 'A': 1,7% | Previsão 'B': 98,3%
Iterações: 100 | Entrada 'B' -> Previsão 'A': 97,4% | Previsão 'B': 2,6%
Iterações: 10000 | Entrada 'A' -> Previsão 'A': 0,0% | Previsão 'B': 100,0%
Iterações: 10000 | Entrada 'B' -> Previsão 'A': 100,0% | Previsão 'B': 0,0%
```

Em cada linha, as duas previsões somam 100%. A sobra depois de A é a chance de repetir A; ela cai de 8,5% para 0,0% quando as iterações vão de 20 a 10 mil.

Com 0 iterações os pesos continuam zerados e as duas entradas respondem 50,0% / 50,0%. Código de saída 0.

`abc` avisa que o argumento precisa ser inteiro e termina com código 1. `-1` avisa que o número não pode ser negativo e também termina com código 1. Nos dois casos o treino não começa.

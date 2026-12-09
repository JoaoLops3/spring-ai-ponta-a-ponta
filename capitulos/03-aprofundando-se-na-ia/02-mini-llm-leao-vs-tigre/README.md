# Mini modelo leão contra tigre

O mesmo cenário do programa anterior, com o ciclo que um modelo de linguagem repete. São 100 mil iterações e a taxa de aprendizado é 0,01. Os dois pesos começam em zero.

Em cada iteração:

1. Sai um token real, leão ou tigre, ainda no cara ou coroa.
2. O softmax transforma os dois pesos em probabilidades que somam 1. Com peso zero nos dois lados, a primeira previsão é 50% e 50%.
3. O erro de cada lado é a probabilidade prevista menos o alvo. O alvo vale 1 para quem venceu e 0 para o outro. No código, `TOKEN_TIGRE` é 1 e `TOKEN_LEAO` é 0, então o ternário monta esse alvo.
4. O peso desce na direção do erro: `peso = peso - 0,01 * erro`.

A cada 10 mil iterações o programa imprime a previsão daquele momento. No fim, imprime os pesos e o softmax final.

O cálculo existe, mas a luta continua sem padrão. O ajuste empurra o peso para o vencedor da rodada e a rodada seguinte sorteia de novo. Por isso a probabilidade passeia perto de 50% e os dois pesos terminam quase simétricos, um positivo e o outro negativo, com o mesmo módulo.

![Diagrama de fluxo do treinamento: pesos zerados, 100 mil ciclos com softmax e erro, saída intermediária e probabilidade final.](figura-3.3-treino-2.jpg)

Figura retirada do livro. Figura 3.3: Treino 2.

## Como rodar

```bash
/opt/homebrew/opt/openjdk@25/bin/java MiniLLMLeaoVsTigre.java
```

## Resultado

Execução de 9 de dezembro de 2026, OpenJDK 27.0.1.1:

```text
Iteração 0 | P(Leão)=0,5000 P(Tigre)=0,5000
Iteração 10000 | P(Leão)=0,4776 P(Tigre)=0,5224
Iteração 20000 | P(Leão)=0,5289 P(Tigre)=0,4711
Iteração 30000 | P(Leão)=0,4746 P(Tigre)=0,5254
Iteração 40000 | P(Leão)=0,4748 P(Tigre)=0,5252
Iteração 50000 | P(Leão)=0,5094 P(Tigre)=0,4906
Iteração 60000 | P(Leão)=0,4930 P(Tigre)=0,5070
Iteração 70000 | P(Leão)=0,4733 P(Tigre)=0,5267
Iteração 80000 | P(Leão)=0,4605 P(Tigre)=0,5395
Iteração 90000 | P(Leão)=0,5161 P(Tigre)=0,4839
Peso Leão: -0.005062933046987917
Peso Tigre: 0.0050629330469877986
Probabilidade Leão: 0.4974685551062237
Probabilidade Tigre: 0.5025314448937763
```

Nenhuma linha passou de 54%. A probabilidade final soma 1 (0,4974685551062237 + 0,5025314448937763). Os pesos têm o mesmo tamanho com sinais opostos: o tigre ficou um pouco à frente nesta execução, cerca de 50,25% contra 49,75%.

Outra execução imprime outros decimais. O desenho permanece: começa em 50/50, oscila perto disso e termina perto disso.

# Simulação leão contra tigre

Cem mil lutas. Cada uma é uma moeda: `Random.nextBoolean()` decide o vencedor, o contador daquele lado sobe, e no fim a taxa é vitórias divididas por 100 mil.

Não existe peso, erro nem correção entre uma luta e a próxima. Repetir o sorteio só deixa a conta mais estável em torno de 50%. Uma execução nova troca os inteiros; as duas taxas continuam perto da metade e somam 1.

![Diagrama de fluxo da simulação: inicialização, 100 mil sorteios, cálculo das taxas e saída no console.](figura-3.2-treino-1.jpg)

Figura retirada do livro. Figura 3.2: Treino 1.

## Como rodar

```bash
/opt/homebrew/opt/openjdk@25/bin/java LeaoVsTigreSimulation.java
```

O comando acima usa o Java 25, que é a versão do livro.

## Resultado

Execução de 9 de dezembro de 2026, OpenJDK 27.0.1.1:

```text
----- Resultado do Treino -----
Total de simulações: 100000
Vitórias do Leão : 50198
Vitórias do Tigre: 49802
Probabilidade estimada  (Leão vence): 0.50198
Probabilidade estimada (Tigre vence): 0.49802
```

Conferência dessa saída: 50.198 + 49.802 = 100.000, e 0,50198 + 0,49802 = 1. O leão ficou 198 lutas acima da metade.

Na próxima execução os inteiros mudam. O que se mantém é a soma exata das vitórias e as duas taxas coladas em 50%.

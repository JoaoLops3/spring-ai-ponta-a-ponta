# Capítulo 4 — Ollama

Ferramenta local para rodar um modelo na máquina. Este capítulo não tem projeto Java. O teste feito aqui é o chat do livro com o `llama3.2`.

## Como foi testado

Ollama 0.40.21, modelo `llama3.2` (padrão, cerca de 2 GB). Comando:

```bash
ollama run llama3.2
```

No `>>>`, o primeiro pedido foi `piada de tecnologia`. No mesmo chat, o segundo foi `conte outra piada.` Para sair, `/bye`.

## Evidência 1

![Chat do llama3.2 respondendo ao pedido de uma piada de tecnologia.](teste-llama3.2-piada.png)

Saída registrada em 9 de dezembro de 2026:

```text
>>> piada de tecnologia
Uma piada de tecnologia!

Por que o computador foi ao psicólogo?

Porque estava com um vírus de depressão!

(Espero que tenha gostado!)

Se quiser mais, posso tentar novamente!
```

O modelo respondeu no chat. Outra execução pode contar outra piada: a resposta não é fixa.

## Evidência 2

Segundo pedido, ainda no `llama3.2`, em 9 de dezembro de 2026.

![Chat do llama3.2 respondendo ao pedido de outra piada.](teste-llama3.2-outra-piada.png)

```text
>>> conte outra piada.
Uma piada de tecnologia!

Por que o smartphone foi ao médico?

Porque tinha um "banco de dados" cheio de problemas!

(Espero que tenha rido!)

Se quiser mais, posso tentar novamente!

Ou, se preferir, posso perguntar algo sobre tecnologia para você responder. Qual é o seu interesse?

(Ex: software, hardware, segurança, etc.)
```

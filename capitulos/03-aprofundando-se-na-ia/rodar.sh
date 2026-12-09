#!/bin/zsh
# O java do PATH neste Mac é o 17. O livro pede Java 25 (void main() e IO).
set -euo pipefail
cd "$(dirname "$0")"

if [[ -x /opt/homebrew/opt/openjdk@25/bin/java ]]; then
  JAVA=/opt/homebrew/opt/openjdk@25/bin/java
elif [[ -x /opt/homebrew/opt/openjdk@27/bin/java ]]; then
  JAVA=/opt/homebrew/opt/openjdk@27/bin/java
else
  JAVA=java
fi

echo "Usando: $("$JAVA" -version 2>&1 | head -n 1)"
echo
echo "=== 1. Simulação leão contra tigre ==="
"$JAVA" 01-simulacao-leao-vs-tigre/LeaoVsTigreSimulation.java

echo
echo "=== 2. Mini modelo leão contra tigre ==="
"$JAVA" 02-mini-llm-leao-vs-tigre/MiniLLMLeaoVsTigre.java

echo
echo "=== 3. Próximo token ==="
"$JAVA" 03-mini-llm-proximo-token/MiniLLM.java
"$JAVA" 03-mini-llm-proximo-token/MiniLLM.java 100
"$JAVA" 03-mini-llm-proximo-token/MiniLLM.java 10000

import java.util.Locale;

public class MiniLLM {

    void main(String[] args) {
        if (args.length > 1) {
            explicarUso();
            System.exit(1);
            return;
        }

        var epochs = 20;
        if (args.length == 1) {
            try {
                epochs = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                IO.println("O argumento precisa ser um número inteiro. Ex.: 20, 100 ou 10000.");
                explicarUso();
                System.exit(1);
                return;
            }
            if (epochs < 0) {
                IO.println("O número de iterações não pode ser negativo.");
                System.exit(1);
                return;
            }
        }

        treinarETestar(epochs);
    }

    void treinarETestar(int epochs) {
        var trainingData = "ABABAB";
        // Linha 0 aprende o que vem depois de A. Linha 1, o que vem depois de B.
        var weights = new double[2][2];

        for (int epoch = 0; epoch < epochs; epoch++) {
            for (int i = 0; i < trainingData.length() - 1; i++) {
                var inputIdx = (trainingData.charAt(i) == 'A') ? 0 : 1;
                var targetIdx = (trainingData.charAt(i + 1) == 'A') ? 0 : 1;

                var probs = softmax(weights[inputIdx]);

                for (int k = 0; k < 2; k++) {
                    var targetVal = (k == targetIdx) ? 1.0 : 0.0;
                    var gradient = probs[k] - targetVal;
                    weights[inputIdx][k] -= 0.1 * gradient;
                }
            }
        }

        var resultA = softmax(weights[0]);
        var resultB = softmax(weights[1]);
        IO.println(linha(epochs, 'A', resultA));
        IO.println(linha(epochs, 'B', resultB));
    }

    String linha(int epochs, char entrada, double[] probs) {
        return "Iterações: " + epochs
                + " | Entrada '" + entrada + "' -> Previsão 'A': " + fmt(probs[0])
                + "% | Previsão 'B': " + fmt(probs[1]) + "%";
    }

    double[] softmax(double[] logits) {
        var exp0 = Math.exp(logits[0]);
        var exp1 = Math.exp(logits[1]);
        var sum = exp0 + exp1;
        return new double[] { exp0 / sum, exp1 / sum };
    }

    String fmt(double val) {
        return String.format(Locale.forLanguageTag("pt-BR"), "%.1f", val * 100);
    }

    void explicarUso() {
        IO.println("Uso: java MiniLLM.java [iteracoes]");
        IO.println("Sem argumento, treina 20 vezes. O livro também usa 100 e 10000.");
    }
}

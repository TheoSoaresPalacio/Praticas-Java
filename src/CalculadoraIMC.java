import java.util.Scanner;
public class CalculadoraIMC {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        String continuar = "s";

        double[] historicoPeso = new double[10];
        double[] historicoAltura = new double[10];
        double[] historicoImc = new double[10];
        String[] historicoClass = new String[10];

        int contador = 0;

        while (continuar.equals("s")) {

            System.out.println("=== ANALISADOR DE IMC ===");
            System.out.println("Digite seu peso (kg): ");
            double pesoUsuario = scanner.nextDouble();
            System.out.println("Digite sua altura (m): ");
            double alturaUsuario = scanner.nextDouble();
            boolean pesoValido = pesoUsuario > 0 && pesoUsuario < 500;
            boolean alturaValida = alturaUsuario > 0 && alturaUsuario < 3.0;
            if (pesoUsuario <= 0 || pesoUsuario > 500) {
                System.out.println("❌Peso inválido! O peso deve estar entre 1 e 500 kgs.");
                System.out.println("Tente Novamente!");
                continue;
            }

            if (alturaUsuario <= 0 || alturaUsuario > 3.0) {
                System.out.println("❌Altura inválida! A altura deve estar entre 0.01 e 3.0 m.");
                System.out.println("Tente Novamente!");
                continue;
            }
            double imc = pesoUsuario / (alturaUsuario * alturaUsuario);
            String classificacao = "";
            if (imc < 18.5) {
                classificacao = "Abaixo do peso";
            } else if (imc < 25.0) {
                classificacao = "Peso normal";
            } else if (imc < 30.0) {
                classificacao = "Sobrepeso";
            } else if (imc < 35.0) {
                classificacao = "Obesidade Grau I";
            } else if (imc < 40.0) {
                classificacao = "Obesidade Grau II";
            } else if (imc > 40.0) {
                classificacao = "Obesidade Grau III";
            }
            System.out.println("\n--- RESULTADO ---");
            System.out.printf("⚖\uFE0FPeso: %.2f kg\n", pesoUsuario);
            System.out.printf("\uD83D\uDCCFAltura: %.2f m\n", alturaUsuario);
            System.out.printf("\uD83D\uDCCAIMC: %.2f\n", imc);
            System.out.println("\uD83C\uDFE5Classificação: " + classificacao);

            double pesoIdeal = 22 * (alturaUsuario * alturaUsuario);
            System.out.println("\n\uD83D\uDCA1Seu peso ideal seria: " + pesoIdeal + "kg\n");

            double diferenca = pesoUsuario - pesoIdeal;
            if (diferenca > 0) {
                System.out.println("   Você está " + diferenca + "kg acima do  peso ideal\n");
            } else if (diferenca < 0) {
                System.out.println("   Você está " + Math.abs(diferenca) + "kg abaixo do peso ideal\n");
            } else {
                System.out.println("   Você está exatamente no peso ideal!");
            }
            System.out.println("\n💬 Mensagem:");
            if (classificacao.equals("Peso normal")) {
                System.out.println("   Parabéns! Continue mantendo hábitos saudáveis! 💚");
            } else if (classificacao.equals("Sobrepeso")) {
                System.out.println("   Considere adotar uma alimentação equilibrada e exercícios! 💛");
            } else if (classificacao.contains("Obesidade")) {
                System.out.println("   Recomendamos consultar um profissional de saúde! ❤️");
            } else if (classificacao.equals("Abaixo do peso")) {
                System.out.println("   Procure orientação nutricional para ganho de peso saudável! 💙");
            }

            historicoPeso[contador] = pesoUsuario;
            historicoAltura[contador] = alturaUsuario;
            historicoImc[contador] = imc;
            historicoClass[contador] = classificacao;
            contador++;
            if (contador >= 10) {
                System.out.println("\n Limite de 10 cálculos atingido!");
                continuar = "n";
            } else {
                System.out.println("\n Deseja calcular novamente? (s/n)");
                scanner.nextLine();
                continuar = scanner.nextLine().toLowerCase();

                if (continuar.equals("s") || continuar.equals("sim")) {
                    System.out.println("\n" + "=".repeat(40) + "\n");
                }
            }
        }
        if (contador > 0) {
            System.out.println("\n\uD83D\uDCDA === HISTÓRICO DE CÁLCULOS ===");

            for (int i = 0; i < contador; i++) {
                System.out.printf("Cáculo %d: Peso=%.2f kg, Altura=%.2f m, IMC=%.2f - %s\n",
                        (i + 1),
                        historicoPeso[i],
                        historicoAltura[i],
                        historicoImc[i],
                        historicoClass[i]);
            }

            double somaIMC = 0;
            for (int i = 0; i < contador; i++) {
                somaIMC += historicoImc[i];
            }
            double imcMedio = somaIMC / contador;

            System.out.printf("\n\uD83D\uDCCA Total de cálculos: %d\n", contador);
            System.out.printf("📈 IMC médio: %.2f\n", imcMedio);
        }
        System.out.println("\n👋 Obrigado por usar o Analisador de IMC!");
        System.out.println("💚 Cuide da sua saúde!");

        scanner.close();
    }
}




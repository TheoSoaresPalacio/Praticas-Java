import java.util.Scanner;
public class CalculadoraDeNotas {
    static void main() {
        ///Recebe 3 notas de um aluno (doubles)
        /// Calcula a média
        /// Usa condicionais para determinar: Aprovado (≥7), Recuperação (5-6.9), Reprovado (<5)
        /// Atenção ao escopo: Declare as variáveis nos lugares corretos! ///
        Scanner scanner = new Scanner(System.in);
        System.out.println("Coloque a primeira nota de 0 a 10!");
        double primeiraNota = scanner.nextDouble();
        System.out.println("Coloque a segunda nota de 0 a 10!");
        double segundaNota = scanner.nextDouble();
        System.out.println("Coloque a terceira nota de 0 a 10!");
        double terceiraNota = scanner.nextDouble();

        double media = (primeiraNota+segundaNota+terceiraNota) / 3;
        if (media >= 7) {
            System.out.println("Aprovado!");
            System.out.println("Sua média foi " + media);
        } else if (media >= 5) {
            System.out.println("Recuperação!");
            System.out.println("Sua média foi " + media);
        } else {
            System.out.println("Reprovado!");
            System.out.println("Sua média foi " + media);
        }
        scanner.close();
    }
}

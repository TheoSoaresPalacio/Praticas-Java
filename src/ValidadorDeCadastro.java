    import java.util.Scanner;
public class ValidadorDeCadastro {
    static void main() {
        /// Recebe: idade (int), nome (String), salário (double)
        /// Condições: idade ≥18, nome não vazio, salário > 0
        /// Se todos válidos: "Cadastro aprovado"
        /// Se algum inválido: especifique qual(is) campo(s) está(ão) errado(s)
        /// Use variáveis boolean para cada validação ///
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bem vindo ao validador de cadastro!");
        System.out.println("Coloque seu nome: ");
        String nome = scanner.nextLine();
        System.out.println("Coloque sua idade: ");
        int idade = scanner.nextInt();
        System.out.println("Coloque seu salário: ");
        double salario = scanner.nextDouble();

        boolean nomeValido = nome != null && !nome.trim().isEmpty();
        boolean idadeValida = idade >= 18;
        boolean salarioValido = salario > 0;

        if (nomeValido && idadeValida && salarioValido) {
            System.out.println("Cadastro aprovado!");
        } else {
            if (!nomeValido) {
                System.out.println("O nome é inválido (campo vazio)");
            }
            if (!idadeValida) {
                System.out.println("A idade é inválida!");
            }
            if (!salarioValido) {
                System.out.println("O salário é inválido!");
            }
        }
        scanner.close();
    }
}

import java.util.Scanner;
public class CalculadoraDeDesconto {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        double descontoAlimento = 10;
        double descontoEletronico = 5;
        double descontoRoupa = 15;

        System.out.println("--- Calculadora de Descontos ---");
        System.out.println("Categoria de Produtos: 1)alimento; 2)eletrônico; 3)roupa; ");
        System.out.println("Descontos para cada categoria: alimento=10% eletrônico=5% roupa=15%");
        System.out.println("Coloque o nome da categoria do seu produto: ");

        String categoriaProduto = scanner.nextLine().toLowerCase();
        System.out.println("Coloque o preço do seu produto: ");

        double precoProduto = scanner.nextDouble();
        double percentualDesconto = 0;
        boolean categoriaValida = true;

        if (categoriaProduto.equals("alimento")){
            percentualDesconto = descontoAlimento;
        } else if (categoriaProduto.equals("eletronico") || categoriaProduto.equals("eletrônico")) {
            percentualDesconto = descontoEletronico;
        } else if (categoriaProduto.equals("roupa")) {
            percentualDesconto = descontoRoupa;
        } else {
            System.out.println("Categoria inválida!");
            categoriaValida = false;
        }
        if (categoriaValida && precoProduto > 0) {
            double valorDesconto = precoProduto * (percentualDesconto / 100);
            double precoFinal = precoProduto - valorDesconto;

            System.out.println("\n--- RESULTADO ---");
            System.out.printf("Preço original: R$ %.2f\n", precoProduto);
            System.out.printf("Desconto (%.0f%%): R$ %.2f\n", percentualDesconto, valorDesconto);
            System.out.printf("Preço final: R$ %.2f\n", precoFinal);

            if (precoFinal > 100) {
                System.out.println("Você ganhou Frete grátis!");
            }
        } else if (precoProduto <= 0) {
                System.out.println("Preço inválido! Deve ser maior que zero");
            }

            scanner.close();
    }
}

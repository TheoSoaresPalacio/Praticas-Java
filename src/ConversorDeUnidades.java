import java.util.Scanner;
    public class ConversorDeUnidades {
        static void main() {
            Scanner scanner = new Scanner(System.in);

            System.out.println("----- Conversor de Unidades -----");
            System.out.println("Você pode converter Temperatura, Distância, Gramas,");
            System.out.println("Para escolher o tipo de unidade que você quer converter digite; ");
            System.out.println("1. Celsius para Fahrenheit");
            System.out.println("2. Quilômetro para Milhas");
            System.out.println("3. Gramas para Libras");
            int opcao = scanner.nextInt();

            double resultado;

            switch (opcao){
                case 1:
                    System.out.println("Digite a temperatura em Celsius: ");
                    double celsius = scanner.nextDouble();
                    resultado = (celsius * 1.8) + 32;

                    System.out.println("A temperatura " + celsius + "°C é igual a " + resultado + "°F");
                    break;
                case 2:
                    System.out.println("Digite a distância em quilômetros: ");
                    double quilometros = scanner.nextDouble();
                    resultado = quilometros * 0.62;

                    System.out.println("A distância " + quilometros + " KM é igual a " + resultado + " MI");
                    break;
                case 3:
                    System.out.println("Digite o peso em gramas: ");
                    double gramas = scanner.nextDouble();
                    resultado = gramas / 453.6;

                    System.out.println("O peso " + gramas + "g é igual a " + resultado + " lbs");
                    break;
            }
        }
    }

    import java.util.Scanner;
public class ConversorCelsiusParaFarenheit {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Coloque a temperatura em graus Celsius");
        int tempCelsius = scanner.nextInt();

        if (tempCelsius >= 0){
            int tempFahrenheit = (tempCelsius * 9/5) + 32;
            System.out.println("A temperatura em Fahrenheit é: " + tempFahrenheit + " Fahrenheit");

        } else {
            int tempFahrenheit = (tempCelsius * 9/5) + 32;
            System.out.println("A temperatura em Fahrenheit é: " + tempFahrenheit + " Fahrenheit");
            System.out.println( "Alerta: Temperatura de congelamento!");
        }
        scanner.close();
    }
}

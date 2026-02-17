import java.util.Scanner;
import java.util.Random;
    public class Jokenpo {
        static void main() {
            Scanner scanner = new Scanner(System.in);
            Random random = new Random();

            System.out.println("----- Vamos Jogar!!! -----");
            System.out.println("Escolha entre essas opções");
            System.out.println("1. Pedra");
            System.out.println("2. Tesoura");
            System.out.println("3. Papel");
            System.out.println("Sua Jogada");

            int escolhaDoJogador = scanner.nextInt();
            int escolhaDoComputador = random.nextInt(3) + 1;
            System.out.println("Você jogou " + escolhaDoJogador);
            System.out.println("O computador jogou " + escolhaDoComputador);
            if (escolhaDoJogador == escolhaDoComputador){
                System.out.println("Empate!!!");
            } else if ((escolhaDoJogador == 1 && escolhaDoComputador == 2) ||
                    (escolhaDoJogador == 2 && escolhaDoComputador == 3) ||
                    (escolhaDoJogador == 3 && escolhaDoComputador == 1)) {
                System.out.println("Você ganhou");

            } else {
                System.out.println("O Computador ganhou");
            }
        }
}

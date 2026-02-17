import java.util.Scanner;
import java.util.Random;

public class AdivinhaçãoNumero {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int limiteMaximo = 1000;
        int numeroSecreto = random.nextInt(limiteMaximo) + 1;

        int palpitesJogador = 0;
        int palpitesComputador = 0;
        int tentativas = 0;
        boolean jogadorAcertou = false;
        boolean computadorAcertou = false;

        System.out.println("----- Bem vindo -----");
        System.out.println("Esse é um jogo de adivinhação entre você e o computador(máquina)");
        System.out.println("Você e a máquina tentarão adivinhar um número entre 1 e 1000");
        System.out.println("Boa Sorte!!!");
        while (!jogadorAcertou && !computadorAcertou){
            System.out.println("/Digite seu palpite: ");

            palpitesJogador = scanner.nextInt();


            palpitesComputador = random.nextInt(limiteMaximo) + 1;
            tentativas++;
            
            if (palpitesJogador < numeroSecreto && palpitesComputador > numeroSecreto) {
                System.out.println("O seu palpite foi muito baixo! Tente novamente agora um pouco mais alto. Seu palpite: " + palpitesJogador);
                System.out.println("O palpite da máquina foi muito alto! Palpite máquina: " + palpitesComputador);
                System.out.println("Vamos tentar novamente!");
            } else if (palpitesJogador > numeroSecreto && palpitesComputador < numeroSecreto) {
                System.out.println("O seu palpite foi muito alto! Tente novamente agora um pouco mais baixo.");
                System.out.println("O palpite da máquina foi muito baixo! Palpite máquina: " + palpitesComputador);
                System.out.println("Vamos tentar novamente!");
            } else if (palpitesJogador > numeroSecreto && palpitesComputador > numeroSecreto) {
                System.out.println("Você e a máquina chutaram muito alto! Palpite da máquina: " + palpitesComputador);
                System.out.println("Tentem Novamente!");
            } else if (palpitesJogador < numeroSecreto && palpitesComputador < numeroSecreto) {
                System.out.println("Você e a máquina chutaram muito baixo! Palpite da máquina: " + palpitesComputador);
                System.out.println("Tentem Novamente!");
            } else if (palpitesJogador == numeroSecreto && palpitesComputador < numeroSecreto) {
                jogadorAcertou = true;
                System.out.println("Parabéns Jogador!!!");
                System.out.println("Você acertou! O número era: " + numeroSecreto);
                System.out.println("A máquina deu um palpite muito baixo nessa tentativa: " + palpitesComputador);
                System.out.println("Você e a máquina tiverão " + tentativas + " tentativas");

            } else if (palpitesJogador == numeroSecreto && palpitesComputador > numeroSecreto) {
                jogadorAcertou = true;
                System.out.println("Parabéns Jogador!!!");
                System.out.println("Você acertou! O número era: " + numeroSecreto);
                System.out.println("A máquina deu um palpite muito alto nessa tentativa: " + palpitesComputador);
                System.out.println("Você e a máquina tiverão " + tentativas + " tentativas");

            } else if (palpitesJogador < numeroSecreto && palpitesComputador == numeroSecreto) {
                computadorAcertou = true;
                System.out.println("A máquina ganhou!!!");
                System.out.println("Ela acertou o número era: " + numeroSecreto);
                System.out.println("Você deu um palpite muito baixo nessa tentativa: " + numeroSecreto);
                System.out.println("Você e a máquina tiverão " + tentativas + " tentativas");

            } else if (palpitesJogador > numeroSecreto && palpitesComputador == numeroSecreto){
                computadorAcertou = true;
                System.out.println("A máquina ganhou!!!");
                System.out.println("Ela acertou o número era: " + numeroSecreto);
                System.out.println("Você deu um palpite muito alto nessa tentativa: " + palpitesJogador);
                System.out.println("Você e a máquina tiverão " + tentativas + " tentativas");


            }


        }
        scanner.close();
        System.out.println("Fim de jogo. Obrigado por jogar!");

    }
}

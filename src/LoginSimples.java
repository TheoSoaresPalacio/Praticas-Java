    import java.util.Scanner;
public class LoginSimples {
    static void main() {
//        Criar um programa que simula um login
//        Usuário correto: "admin" / Senha correta: "1234"
//        Dar 3 tentativas ao usuário
//        Se acertar: "Login bem-sucedido!"
//        Se errar 3 vezes: "Conta bloqueada!"
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bem Vindo de volta!");
        System.out.println("Faça login na sua conta.");
        boolean loginSucesso = false;
        String usuarioValido = "admin";
        String senhaValida = "1234";
        for (int i = 0; i < 3; i++) {
            System.out.println("Tentativa " + (i + 1) + " de 3");
            System.out.println("Coloque o seu usuário: ");
            String usuario = scanner.nextLine();

            System.out.println("Coloque sua senha: ");
            String senha = scanner.nextLine();

            if (usuario.equals(usuarioValido) && senha.equals(senhaValida)) {
                System.out.println("Login bem-sucedido!");
                loginSucesso = true;
                break;
            } else {
                System.out.println("Seu usuário ou senha está incorreto! Tente novamente.");

            }


        }
        if (!loginSucesso) {
            System.out.println("Conta bloqueada!");

        }
    }
}

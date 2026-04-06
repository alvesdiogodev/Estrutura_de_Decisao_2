import java.util.Scanner;

public class dois_logins {
    void main() {
        Scanner leitor = new Scanner(System.in);

        // Entrada
        System.out.print("Digite o usuário: ");
        String usuario = leitor.next();

        System.out.print("Digite a senha: ");
        String senha = leitor.next();

        //Processamento
        if ((usuario.equals("atila") && senha.equals("12345")) ||
                (usuario.equals("olivi") && senha.equals("54321"))) {
        //Saida
            System.out.println("Seja bem vindo!");
        } else {
            System.out.println("Usuário e senha não conferem");
        }
    }
}
import java.util.Scanner;

public class validar_int {
    void main() {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        String entrada = leitor.nextLine();


        if (entrada.isBlank()) {
            System.out.println("Dado inválido");
        } else {

            int numero = Integer.parseInt(entrada);
            System.out.println("O número digitado foi: " + numero);
        }
    }
}
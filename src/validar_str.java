import java.util.Scanner;

public class validar_str {
    void main() {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite algo: ");

        String texto = leitor.nextLine();


        if (texto.isBlank()) {
            System.out.println("Dado inválido");
        } else {
            System.out.println("Você digitou: " + texto);
        }
    }
}
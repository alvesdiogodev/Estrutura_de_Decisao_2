import java.util.Scanner;

public class viagens {
    void main() {
        Scanner leitor = new Scanner(System.in);

        // Entrada
        System.out.print("Qual a distância da viagem em km? ");
        double distancia = leitor.nextDouble();

        double preco;

        // Processamento
        if (distancia <= 200) {

            preco = distancia * 0.50;
        } else {

            preco = distancia * 0.45;
        }

        // Saída
        System.out.println("Distância percorrida: " + distancia + " km");
        System.out.println("O preço da passagem é: R$ " + preco);
    }
}
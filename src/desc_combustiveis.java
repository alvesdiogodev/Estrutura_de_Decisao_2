import java.util.Scanner;

public class desc_combustiveis {
    void main() {
        Scanner leitor = new Scanner(System.in);


        double precoGasolina = 4.95;
        double precoAlcool = 2.89;

        // Entrada
        System.out.print("Digite o tipo de combustível (A-Álcool, G-Gasolina): ");
        String tipo = leitor.next().toUpperCase(); // Converte para maiúsculo para evitar erro com 'a' ou 'g'

        System.out.print("Digite a quantidade de litros: ");
        double litros = leitor.nextDouble();

        double valorFinal = 0;

        // Processamento 1
        if (tipo.equals("A")) {
            if (litros <= 20) {

                valorFinal = litros * (precoAlcool * 0.97);
            } else {

                valorFinal = litros * (precoAlcool * 0.95);
            }
            System.out.println("Combustível: Álcool");
        }
        // Processamento 2
        else if (tipo.equals("G")) {
            if (litros <= 20) {

                valorFinal = litros * (precoGasolina * 0.96);
            } else {

                valorFinal = litros * (precoGasolina * 0.94);
            }
            System.out.println("Combustível: Gasolina");
        }
        else {
            System.out.println("Tipo de combustível inválido!");
        }

        // Saída
        if (valorFinal > 0) {
            System.out.println("Litros vendidos: " + litros);
            System.out.println("Valor total a pagar: R$ " + valorFinal);
        }
    }
}
import java.util.Scanner;

public class black_friday {
    void main() {
        Scanner entrada = new Scanner(System.in);

        // Entrada
        System.out.print("Informe o preço total da venda: R$ ");
        double precoOriginal = entrada.nextDouble();

        // tabela de descontos
        System.out.println("\n--- FORMAS DE PAGAMENTO ---");
        System.out.println("1. À vista (em espécie) - 10% OFF");
        System.out.println("2. Cartão de débito     - 5% OFF");
        System.out.println("3. Cartão de crédito    - 3% OFF");
        System.out.println("4. PIX                  - 7.5% OFF");
        System.out.print("Escolha a opção (1-4): ");
        int opcao = entrada.nextInt();

        double valorFinal;

        // Processamento
        if (opcao == 1) {
            valorFinal = precoOriginal * 0.90; // Retira 10%
        } else if (opcao == 2) {
            valorFinal = precoOriginal * 0.95; // Retira 5%
        } else if (opcao == 3) {
            valorFinal = precoOriginal * 0.97; // Retira 3%
        } else if (opcao == 4) {
            valorFinal = precoOriginal * 0.925; // Retira 7.5%
        } else {
            System.out.println("Opção de pagamento inválida!");
            valorFinal = precoOriginal; // Sem desconto se a opção for errada
        }

        // Saída
        if (opcao >= 1 && opcao <= 4) {
            System.out.println("******************************");
            System.out.println("Valor original: R$ " + precoOriginal);
            System.out.println("Valor com desconto: R$ " + valorFinal);
            System.out.println("******************************");
        }
    }
}
import java.util.Scanner;

public class grandezas {
    void main() {
        Scanner leitor = new Scanner(System.in);

        System.out.println("******************************");
        System.out.println("CÁLCULO DE GRANDEZAS ELÉTRICAS");
        System.out.println("******************************");
        System.out.println("1. Tensão (em Volt)");
        System.out.println("2. Resistência (em Ohm)");
        System.out.println("3. Corrente (em Ampére)");
        System.out.println("4. Sair do programa");
        System.out.println("******************************");
        System.out.print("Qual grandeza deseja calcular? ");

        int opcao = leitor.nextInt();

        if (opcao == 1) {

            System.out.print("Informe a Resistência (R): ");
            double r = leitor.nextDouble();
            System.out.print("Informe a Corrente (I): ");
            double i = leitor.nextDouble();
            double u = r * i;
            System.out.println("A Tensão é: " + u + " V");

        } else if (opcao == 2) {

            System.out.print("Informe a Tensão (U): ");
            double u = leitor.nextDouble();
            System.out.print("Informe a Corrente (I): ");
            double i = leitor.nextDouble();
            double r = u / i;
            System.out.println("A Resistência é: " + r + " Ώ");

        } else if (opcao == 3) {

            System.out.print("Informe a Tensão (U): ");
            double u = leitor.nextDouble();
            System.out.print("Informe a Resistência (R): ");
            double r = leitor.nextDouble();
            double i = u / r;
            System.out.println("A Corrente é: " + i + " A");

        } else if (opcao == 4) {
            System.out.println("Saindo do programa...");

        } else {
            System.out.println("Opção inválida!");
        }
    }
}
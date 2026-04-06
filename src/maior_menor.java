import java.util.Scanner;

void main() {
    Scanner leitor = new Scanner(System.in);

    // Entrada
    System.out.print("Digite o primeiro número: ");
    double num1 = leitor.nextDouble();

    System.out.print("Digite o segundo número: ");
    double num2 = leitor.nextDouble();

    System.out.print("Digite o terceiro número: ");
    double num3 = leitor.nextDouble();

    // Processamento
    double maior = Math.max(num1, Math.max(num2, num3));


    double menor = Math.min(num1, Math.min(num2, num3));


    double soma = num1 + num2 + num3;


    double media = soma / 3;

    // Saída

    System.out.println("maior = " + maior);
    System.out.println("menor = " + menor);
    System.out.println("soma = " + soma);
    System.out.println("media = " + media);
}
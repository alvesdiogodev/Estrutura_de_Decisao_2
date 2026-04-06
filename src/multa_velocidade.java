import static java.lang.IO.*;


void main() {
    Scanner leitor = new Scanner (System.in);
    System.out.print("Digite a Velocidade: ");


    double velocidade = leitor.nextDouble();
    double limite = 80.0;

    if (velocidade > limite) {

        double excesso = velocidade - limite;
        double multa = excesso * 50;


        System.out.println("Limite = 80km/h");
        System.out.print("Excedeu ");
        System.out.print(excesso);
        System.out.println("km/h");


        System.out.print("Valor da Multa: R$ ");
        System.out.println(multa);

    } else {
        System.out.println("Velocidade dentro do Limite!");
    }
}

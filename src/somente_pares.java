public class somente_pares {
    void main() {
        int contador = 1;

        System.out.println("NÚMEROS PARES (1 a 100)");

        while (contador <= 100) {


            if (contador % 2 == 0) {
                System.out.println(contador);
            }


            contador++;
        }
    }
}
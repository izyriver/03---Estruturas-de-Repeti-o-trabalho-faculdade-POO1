//6. Faça um programa que imprima na tela apenas os números ímpares entre 1 e 50.

public class impares1A50 {
    public static void main(String[] args) {
        int numero = 1; // Começa do número 1

        while (numero <= 50) {
            if (numero % 2 != 0) {
                System.out.println(numero);
            }
            numero++;
        }
    }
}

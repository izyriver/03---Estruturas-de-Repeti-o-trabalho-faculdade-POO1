//18. Altere o programa de cálculo dos números primos, informando, caso o número não seja
//primo, por quais número ele é divisível.

import java.util.Scanner;

public class casoNaoPrimo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num;
        do {
            System.out.print("Digite um número inteiro maior que 1: ");
            num = sc.nextInt();
        } while (num <= 1); // Garante que o número seja maior que 1

        int divisor = 2;
        boolean ehPrimo = true;
        String divisores = "";

        do {
            if (num % divisor == 0) {
                ehPrimo = false;
                divisores += divisor + " ";
            }
            divisor++;
        } while (divisor <= num / 2); // Não precisa checar além da metade do número

        if (ehPrimo) {
            System.out.println(num + " é um número primo.");
        } else {
            System.out.println(num + " não é primo.");
            System.out.println("É divisível por: " + divisores);
        }

        sc.close();
    }
}

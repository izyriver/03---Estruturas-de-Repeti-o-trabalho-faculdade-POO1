//14. Faça um programa que mostre os n termos da Série a seguir:
//• S = 1/1 + 2/3 + 3/5 + 4/7 + 5/9 + ... + n/m.

import java.util.Scanner;

public class termosDaSerie {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite o valor de n (número de termos): ");
        int n = scanner.nextInt();

        int numerador = 1;
        int denominador = 1;
        double soma = 0.0;

        while (numerador <= n) {
            double termo = (double) numerador / denominador;
            soma += termo;

            System.out.printf("Termo %d: %d/%d = %.4f\n", numerador, numerador, denominador, termo);

            numerador++;
            denominador += 2;
        }

        System.out.printf("\nSoma da série com %d termos: %.4f\n", n, soma);
        
        scanner.close();
    }
}

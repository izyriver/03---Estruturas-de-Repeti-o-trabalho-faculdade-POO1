//16. Faça um programa que, dado um conjunto de N números, determine o menor valor, o
//maior valor e a soma dos valores.

import java.util.Scanner;

public class menorMaiorSoma {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos números você vai digitar? ");
        int N = sc.nextInt();

        int menor = Integer.MAX_VALUE; // Inicializa com o maior valor possível
        int maior = Integer.MIN_VALUE; // Inicializa com o menor valor possível
        int soma = 0;

        for (int i = 0; i < N; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            int num = sc.nextInt();

            if (num < menor) {
                menor = num;
            }
            if (num > maior) {
                maior = num;
            }
            soma += num;
        }

        System.out.println("Menor valor: " + menor);
        System.out.println("Maior valor: " + maior);
        System.out.println("Soma dos valores: " + soma);

        sc.close();
    }
}

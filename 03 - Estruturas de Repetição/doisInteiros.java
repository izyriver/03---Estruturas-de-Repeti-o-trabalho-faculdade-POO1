//7. Faça um programa que receba dois números inteiros e gere os números inteiros que estão
//no intervalo compreendido por eles.

import java.util.Scanner;

public class doisInteiros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada dos dois números
        System.out.print("Digite o primeiro número inteiro: ");
        int num1 = scanner.nextInt();

        System.out.print("Digite o segundo número inteiro: ");
        int num2 = scanner.nextInt();

        System.out.println("Números no intervalo entre " + num1 + " e " + num2 + ":");

        // Determinar o menor e o maior número
        int inicio = Math.min(num1, num2) + 1;
        int fim = Math.max(num1, num2);

        // Estrutura de repetição while
        while (inicio < fim) {
            System.out.println(inicio);
            inicio++;
        }

        scanner.close();
    }
}

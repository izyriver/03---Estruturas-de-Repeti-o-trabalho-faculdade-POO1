//11. Faça um programa que peça 10 números inteiros, calcule e mostre a quantidade de
//números pares e a quantidade de números impares.

import java.util.Scanner;

public class dezInteiros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int contador = 0;
        int pares = 0;
        int impares = 0;

        while (contador < 10) {
            System.out.print("Digite o " + (contador + 1) + "º número inteiro: ");
            int numero = scanner.nextInt();

            if (numero % 2 == 0) {
                pares++;
            } else {
                impares++;
            }

            contador++;
        }

        System.out.println("\nQuantidade de números pares: " + pares);
        System.out.println("Quantidade de números ímpares: " + impares);

        scanner.close();
    }
}

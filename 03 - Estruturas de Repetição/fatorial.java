//13. Faça um programa que calcule o fatorial de um número inteiro fornecido pelo usuário.
//Ex.: 5!=5.4.3.2.1=120

import java.util.Scanner;

public class fatorial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita ao usuário o número
        System.out.print("Digite um número inteiro para calcular o fatorial: ");
        int numero = scanner.nextInt();

        // Verifica se o número é negativo
        if (numero < 0) {
            System.out.println("Não é possível calcular o fatorial de número negativo.");
        } else {
            long fatorial = 1; // Usa long para suportar números grandes
            System.out.print(numero + "! = ");

            // Loop para calcular o fatorial
            for (int i = numero; i > 0; i--) {
                fatorial *= i;
                System.out.print(i);
                if (i > 1) {
                    System.out.print(" x ");
                }
            }

            // Exibe o resultado
            System.out.println(" = " + fatorial);
        }

        scanner.close();
    }
}

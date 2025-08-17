//9. Desenvolva um gerador de tabuada, capaz de gerar a tabuada de qualquer número inteiro
//entre 1 a 10. O usuário deve informar de qual numero ele deseja ver a tabuada. A saída deve
//ser conforme o exemplo abaixo:
//• Tabuada de 5:
//5 x 1 = 5
//5 x 2 = 10
//...
//5 x 10 = 50

import java.util.Scanner;

public class tabuada {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;

        // Solicita ao usuário um número entre 1 e 10
        do {
            System.out.print("Digite um número entre 1 e 10 para ver a tabuada: ");
            numero = scanner.nextInt();

            if (numero < 1 || numero > 10) {
                System.out.println("Número inválido. Tente novamente.");
            }
        } while (numero < 1 || numero > 10);

        System.out.println("\nTabuada de " + numero + ":");

        // ----------- USANDO FOR -----------
        System.out.println("\nUsando FOR:");
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

        // ----------- USANDO WHILE -----------
        System.out.println("\nUsando WHILE:");
        int i = 1;
        while (i <= 10) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i++;
        }

        // ----------- USANDO DO-WHILE -----------
        System.out.println("\nUsando DO-WHILE:");
        i = 1;
        do {
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i++;
        } while (i <= 10);

        scanner.close();
    }
}

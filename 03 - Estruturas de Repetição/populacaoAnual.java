//4. Supondo que a população de um país A seja da ordem de 80000 habitantes com uma taxa
//anual de crescimento de 3% e que a população de B seja 200000 habitantes com uma taxa de
//crescimento de 1.5%. Faça um programa que calcule e escreva o número de anos necessários
//para que a população do país A ultrapasse ou iguale a população do país B, mantidas as
//taxas de crescimento. Altere o programa anterior permitindo ao usuário informar as
//populações e as taxas de crescimento iniciais. Valide a entrada e permita repetir a
//operação.

import java.util.Scanner;

public class populacaoAnual {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char repetir;

        do {
            // Entradas e validações
            int populacaoA, populacaoB;
            double taxaA, taxaB;

            do {
                System.out.print("Informe a população do país A (número positivo): ");
                populacaoA = scanner.nextInt();
            } while (populacaoA <= 0);

            do {
                System.out.print("Informe a taxa de crescimento anual do país A (em %, entre 0 e 100): ");
                taxaA = scanner.nextDouble();
            } while (taxaA <= 0 || taxaA > 100);

            do {
                System.out.print("Informe a população do país B (número positivo): ");
                populacaoB = scanner.nextInt();
            } while (populacaoB <= 0);

            do {
                System.out.print("Informe a taxa de crescimento anual do país B (em %, entre 0 e 100): ");
                taxaB = scanner.nextDouble();
            } while (taxaB <= 0 || taxaB > 100);

            // Cálculo dos anos necessários
            int anos = 0;
            int a = populacaoA;
            int b = populacaoB;

            do {
                a += (a * taxaA / 100);
                b += (b * taxaB / 100);
                anos++;
            } while (a < b);

            System.out.println("Número de anos necessários para que a população de A ultrapasse ou iguale B: " + anos);

            // Repetir operação
            System.out.print("Deseja realizar outra operação? (S/N): ");
            repetir = scanner.next().toUpperCase().charAt(0);

        } while (repetir == 'S');

        scanner.close();
        System.out.println("Programa encerrado.");
    }
}

//24. Faça um programa que calcule o valor total investido por um colecionador em sua
//coleção de CDs e o valor médio gasto em cada um deles. O usuário deverá informar a
//quantidade de CDs e o valor para em cada um.

import java.util.Scanner;

public class totalInvestido {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double totalInvestido = 0.0;
        int quantidadeCDs;

        System.out.print("Informe a quantidade de CDs: ");
        quantidadeCDs = scanner.nextInt();

        // Loop para ler o valor de cada CD
        for (int i = 1; i <= quantidadeCDs; i++) {
            System.out.print("Informe o valor do CD " + i + ": R$ ");
            double valorCD = scanner.nextDouble();
            totalInvestido += valorCD;
        }

        // Calcula a média
        double media = 0.0;
        if (quantidadeCDs > 0) {
            media = totalInvestido / quantidadeCDs;
        }

        // Exibe os resultados
        System.out.printf("\nValor total investido: R$ %.2f\n", totalInvestido);
        System.out.printf("Valor médio por CD: R$ %.2f\n", media);

        scanner.close();
    }
}

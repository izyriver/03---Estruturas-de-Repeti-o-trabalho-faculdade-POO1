//21. Faça um programa que peça para n pessoas a sua idade, ao final o programa devera
//verificar se a média de idade da turma varia entre 0 e 25,26 e 60 e maior que 60; e então,
//dizer se a turma é jovem, adulta ou idosa, conforme a média calculada.

import java.util.Scanner;

public class mediaIdade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        int somaIdades = 0;

        System.out.print("Digite o número de pessoas: ");
        n = scanner.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Digite a idade da pessoa " + i + ": ");
            int idade = scanner.nextInt();
            somaIdades += idade;
        }

        double media = (double) somaIdades / n;

        System.out.printf("Média de idade: %.2f\n", media);

        if (media >= 0 && media <= 25) {
            System.out.println("A turma é jovem.");
        } else if (media <= 60) {
            System.out.println("A turma é adulta.");
        } else {
            System.out.println("A turma é idosa.");
        }

        scanner.close();
    }
}

//20. Faça um programa que calcule e mostre a média aritmética de N notas.

import java.util.Scanner;

public class mediaNNotas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Quantas notas você deseja inserir? ");
        int n = scanner.nextInt();

        int contador = 0;
        double soma = 0;

        while (contador < n) {
            System.out.print("Digite a nota " + (contador + 1) + ": ");
            double nota = scanner.nextDouble();

            // validação simples
            if (nota < 0 || nota > 10) {
                System.out.println("Nota inválida. Digite uma nota entre 0 e 10.");
                continue; // volta para o início do laço sem incrementar o contador
            }

            soma += nota;
            contador++;
        }

        double media = soma / n;
        System.out.println("A média das notas é: " + media);

        scanner.close();
    }
}

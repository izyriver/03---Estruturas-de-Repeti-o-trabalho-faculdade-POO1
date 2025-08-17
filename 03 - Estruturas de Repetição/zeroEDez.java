//1. Faça um programa que peça uma nota, entre zero e dez. Mostre uma mensagem caso o valor
//seja inválido e continue pedindo até que o usuário informe um valor válido.

import java.util.Scanner;

public class zeroEDez {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double nota;

        // Vamos usar um for "infinito" e sair dele quando a nota for válida
        for (;;) {
            System.out.print("Digite uma nota entre 0 e 10: ");
            nota = scanner.nextDouble();

            if (nota >= 0 && nota <= 10) {
                System.out.println("Nota válida: " + nota);
                break; // sai do loop
            } else {
                System.out.println("Valor inválido! Tente novamente.");
            }

            scanner.close(); 
        }

        scanner.close();
    }
}

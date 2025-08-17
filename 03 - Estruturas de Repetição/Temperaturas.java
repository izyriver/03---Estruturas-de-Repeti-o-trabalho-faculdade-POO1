//28. O Departamento Estadual de Meteorologia lhe contratou para desenvolver um programa
//que leia as um conjunto indeterminado de temperaturas, e informe ao final a menor e a
//maior temperaturas informadas, bem como a média das temperaturas.

import java.util.Scanner;

public class Temperaturas {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        double temperatura;
        double menor = Double.MAX_VALUE;
        double maior = Double.MIN_VALUE;
        double soma = 0;
        int count = 0;

        System.out.println("Digite as temperaturas (digite 'sair' para encerrar):");

        while (true) {
            System.out.print("Temperatura #" + (count + 1) + ": ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("sair")) {
                break;
            }

            try {
                temperatura = Double.parseDouble(input);
                if (temperatura < menor) {
                    menor = temperatura;
                }
                if (temperatura > maior) {
                    maior = temperatura;
                }
                soma += temperatura;
                count++;
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número ou 'sair' para encerrar.");
            }
        }

        if (count > 0) {
            double media = soma / count;
            System.out.println("\n--- Resultado ---");
            System.out.printf("Menor temperatura: %.2f°C\n", menor);
            System.out.printf("Maior temperatura: %.2f°C\n", maior);
            System.out.printf("Média das temperaturas: %.2f°C\n", media);
        } else {
            System.out.println("Nenhuma temperatura válida foi informada.");
        }

        scanner.close();
    }
}

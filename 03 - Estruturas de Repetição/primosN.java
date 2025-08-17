//19. Faça um programa que mostre todos os primos entre 1 e N sendo N um número inteiro
//fornecido pelo usuário. O programa deverá mostrar também o número de divisões que ele
//executou para encontrar os números primos.

import java.util.Scanner;

public class primosN {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N, totalDivisoes = 0;

        System.out.print("Digite um número inteiro N: ");
        N = scanner.nextInt();

        System.out.println("Números primos entre 1 e " + N + ":");

        for (int i = 2; i <= N; i++) {
            boolean primo = true;

            // Verifica se o número i é primo
            for (int j = 2; j <= Math.sqrt(i); j++) {
                totalDivisoes++;
                if (i % j == 0) {
                    primo = false;
                    break; // Se achou um divisor, não é primo
                }
            }

            if (primo) {
                System.out.print(i + " ");
            }

            scanner.close();
        }

        System.out.println("\n\nTotal de divisões executadas: " + totalDivisoes);
    }
}

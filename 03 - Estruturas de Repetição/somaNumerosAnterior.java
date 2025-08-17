//8. Altere o programa anterior para mostrar no final a soma dos números.

import java.util.Scanner;

public class somaNumerosAnterior {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Receber os dois números
        System.out.print("Digite o primeiro número inteiro: ");
        int num1 = scanner.nextInt();

        System.out.print("Digite o segundo número inteiro: ");
        int num2 = scanner.nextInt();

        // Determinar o menor e o maior
        int menor = Math.min(num1, num2);
        int maior = Math.max(num1, num2);

        int atual = menor + 1;
        int soma = 0;

        System.out.println("Números no intervalo entre " + menor + " e " + maior + ":");

        // Estrutura DO-WHILE
        if (atual < maior) {
            do {
                System.out.print(atual + " ");
                soma += atual;
                atual++;
            } while (atual < maior);
        } else {
            System.out.println("Não há números no intervalo.");
        }

        System.out.println("\nSoma dos números do intervalo: " + soma);

        scanner.close();
    }
}

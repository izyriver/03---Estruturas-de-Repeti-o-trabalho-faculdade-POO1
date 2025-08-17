//10. Faça um programa que peça dois números, base e expoente, calcule e mostre o primeiro
//número elevado ao segundo número. Não utilize a função de potência da linguagem.

import java.util.Scanner;

public class baseEExpoente {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita os números ao usuário
        System.out.print("Digite a base: ");
        int base = scanner.nextInt();

        System.out.print("Digite o expoente (inteiro não-negativo): ");
        int expoente = scanner.nextInt();

        // Validação simples para evitar expoentes negativos
        if (expoente < 0) {
            System.out.println("O expoente deve ser um número inteiro não-negativo.");
        } else {
            int resultado = 1;

            // Estrutura de repetição FOR para calcular a potência
            for (int i = 0; i < expoente; i++) {
                resultado *= base;
            }

            // Exibe o resultado
            System.out.println(base + " elevado a " + expoente + " é: " + resultado);
        }

        scanner.close();
    }
}

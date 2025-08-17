//17. Faça um programa que peça um número inteiro e determine se ele é ou não um número
//primo. Um número primo é aquele que é divisível somente por ele mesmo e por 1.

import java.util.Scanner;

public class numeroPrimo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite um número inteiro: ");
        int num = scanner.nextInt();
        
        // Números menores que 2 não são primos
        if (num < 2) {
            System.out.println(num + " não é um número primo.");
            scanner.close();
            return;
        }
        
        int divisor = 2;
        boolean ehPrimo = true;
        
        while (divisor <= num / 2) {
            if (num % divisor == 0) {
                ehPrimo = false;
                break;
            }
            divisor++;
        }
        
        if (ehPrimo) {
            System.out.println(num + " é um número primo.");
        } else {
            System.out.println(num + " não é um número primo.");
        }
        
        scanner.close();
    }
}

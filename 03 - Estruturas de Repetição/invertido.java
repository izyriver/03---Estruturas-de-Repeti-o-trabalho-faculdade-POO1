//• Faça um programa que peça um numero inteiro positivo e em seguida mostre este numero 
//invertido.
//• Exemplo:
//12376489
//=> 98467321

import java.util.Scanner;

public class invertido {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;

        // Solicita um número positivo
        do {
            System.out.print("Digite um número inteiro positivo: ");
            numero = scanner.nextInt();
        } while (numero <= 0);

        int invertido = 0;
        int resto;

        // Inverte o número usando do-while
        do {
            resto = numero % 10;
            invertido = invertido * 10 + resto;
            numero /= 10;
        } while (numero != 0);

        System.out.println("Número invertido: " + invertido);

        scanner.close();
    }
}

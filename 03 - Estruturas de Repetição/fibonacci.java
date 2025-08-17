//12. A série de Fibonacci é formada pela seqüência 1,1,2,3,5,8,13,21,34,55,... Faça um
//programa capaz de gerar a série até o n−ésimo termo.

import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite o número de termos da série de Fibonacci: ");
        int n = scanner.nextInt();

        int primeiro = 1, segundo = 1;
        int contador = 2; // já temos os dois primeiros termos

        // Imprime os dois primeiros termos
        System.out.print("Série de Fibonacci: " + primeiro + " " + segundo);

        // Gera os termos seguintes usando DO-WHILE
        do {
            int proximo = primeiro + segundo;
            System.out.print(" " + proximo);

            // Atualiza os valores
            primeiro = segundo;
            segundo = proximo;
            contador++;
        } while (contador < n);

        scanner.close();
    }
}

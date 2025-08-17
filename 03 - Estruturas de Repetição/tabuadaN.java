//29. Desenvolva um programa que faça a tabuada de um número qualquer inteiro que será
//digitado pelo usuário, mas a tabuada não deve necessariamente iniciar em 1 e terminar em
//10, o valor inicial e final devem ser informados também pelo usuário, conforme exemplo
//abaixo:
//• Montar a tabuada de: 5
//Começar por: 4
//Terminar em: 7
//Vou montar a tabuada de 5 começando em 4 e terminando em 7:
//5 x 4 = 20
//5 x 5 = 25
//5 x 6 = 30
//5 x 7 = 35

//Obs: Você deve verificar se o usuário não digitou o final menor que o inicial.

import java.util.Scanner;

public class tabuadaN {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int numero, inicio, fim;

        // Solicita o número da tabuada
        System.out.print("Montar a tabuada de: ");
        numero = input.nextInt();

        // Solicita o valor inicial
        System.out.print("Começar por: ");
        inicio = input.nextInt();

        // Solicita o valor final
        System.out.print("Terminar em: ");
        fim = input.nextInt();

        // Verifica se o final é menor que o início
        while (fim < inicio) {
            System.out.println("O valor final não pode ser menor que o inicial. Tente novamente.");
            System.out.print("Terminar em: ");
            fim = input.nextInt();
        }

        System.out.println("\nVou montar a tabuada de " + numero + " começando em " + inicio + " e terminando em " + fim + ":\n");

        int contador = inicio;

        // Estrutura de repetição do-while
        do {
            System.out.println(numero + " x " + contador + " = " + (numero * contador));
            contador++;
        } while (contador <= fim);

        input.close();
    }
}

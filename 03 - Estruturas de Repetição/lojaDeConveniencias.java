//27. O Sr. Manoel Joaquim expandiu seus negócios para além dos negócios de 1,99 e agora
//possui uma loja de conveniências. Faça um programa que implemente uma caixa
//registradora rudimentar. O programa deverá receber um número desconhecido de valores
//referentes aos preços das mercadorias. Um valor zero deve ser informado pelo operador para
//indicar o final da compra. O programa deve então mostrar o total da compra e perguntar o
//valor em dinheiro que o cliente forneceu, para então calcular e mostrar o valor do troco.
//Após esta operação, o programa deverá voltar ao ponto inicial, para registrar a próxima
//compra. A saída deve ser conforme o exemplo abaixo:

//• Lojas Tabajara
//Produto 1: R$ 2.20
//Produto 2: R$ 5.80
//Produto 3: R$ 0
//Total: R$ 9.00
//Dinheiro: R$ 20.00
//Troco: R$ 11.00
//...

import java.util.Scanner;

public class lojaDeConveniencias {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int compraNumero = 1;
        
        while (true) {
            System.out.println("Lojas Tabajara - Compra #" + compraNumero);
            double total = 0.0;
            double preco;
            int produto = 1;

            // Entrada dos preços com FOR (simulado com break)
            for (; true; produto++) {
                System.out.print("Produto " + produto + ": R$ ");
                preco = scanner.nextDouble();
                if (preco == 0) {
                    break;
                }
                total += preco;
            }

            System.out.printf("Total: R$ %.2f%n", total);

            System.out.print("Dinheiro: R$ ");
            double dinheiro = scanner.nextDouble();

            while (dinheiro < total) {
                System.out.println("Valor insuficiente. Digite um valor maior ou igual ao total.");
                System.out.print("Dinheiro: R$ ");
                dinheiro = scanner.nextDouble();
            }

            double troco = dinheiro - total;
            System.out.printf("Troco: R$ %.2f%n", troco);
            System.out.println();

            compraNumero++; // Próxima compra

            scanner.close();
        }
        
    }
}

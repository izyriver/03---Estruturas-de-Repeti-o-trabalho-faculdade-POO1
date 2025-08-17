//26. O Sr. Manoel Joaquim acaba de adquirir uma panificadora e pretende implantar a
//metodologia da tabelinha, que já é um sucesso na sua loja de 1,99. Você foi contratado para
//desenvolver o programa que monta a tabela de preços de pães, de 1 até 50 pães, a partir do
//preço do pão informado pelo usuário, conforme o exemplo abaixo:
//• Preço do pão: R$ 0.18
//Panificadora Pão de Ontem - Tabela de preços
//1 - R$ 0.18
//2 - R$ 0.36
//...
//50 - R$ 9.00

import java.util.Scanner;

public class panificadora {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Informe o preço do pão: R$ ");
        double precoPao = scanner.nextDouble();
        
        int quantidade = 1;
        
        System.out.println("\nPanificadora Pão de Ontem - Tabela de preços");
        
        // Estrutura DO-WHILE
        do {
            double precoTotal = quantidade * precoPao;
            System.out.printf("%d - R$ %.2f%n", quantidade, precoTotal);
            quantidade++;
        } while (quantidade <= 50);
        
        scanner.close();
    }
}

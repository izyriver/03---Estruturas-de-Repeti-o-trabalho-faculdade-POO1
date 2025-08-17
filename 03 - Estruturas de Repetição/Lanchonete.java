//35. O cardápio de uma lanchonete é o seguinte:
//• Especificação Código Preço
//Cachorro Quente 100 R$ 1,20
//Bauru Simples 101 R$ 1,30
//Bauru com ovo 102 R$ 1,50
//Hambúrguer 103 R$ 1,20
//Cheeseburguer 104 R$ 1,30
//Refrigerante 105 R$ 1,00

//Faça um programa que leia o código dos itens pedidos e as quantidades desejadas. Calcule e
//mostre o valor a ser pago por item (preço * quantidade) e o total geral do pedido. Considere
//que o cliente deve informar quando o pedido deve ser encerrado.

import java.util.Scanner;

public class Lanchonete {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int codigo, quantidade;
        double totalPedido = 0;

        System.out.println("===== CARDÁPIO =====");
        System.out.println("100 - Cachorro Quente - R$ 1,20");
        System.out.println("101 - Bauru Simples    - R$ 1,30");
        System.out.println("102 - Bauru com Ovo    - R$ 1,50");
        System.out.println("103 - Hambúrguer       - R$ 1,20");
        System.out.println("104 - Cheeseburguer    - R$ 1,30");
        System.out.println("105 - Refrigerante     - R$ 1,00");
        System.out.println("Digite 0 para encerrar o pedido.\n");

        do {
            System.out.print("Digite o código do item (ou 0 para encerrar): ");
            codigo = scanner.nextInt();

            if (codigo == 0) {
                break;
            }

            System.out.print("Digite a quantidade: ");
            quantidade = scanner.nextInt();

            double preco = 0;
            String nomeProduto = "";

            switch (codigo) {
                case 100:
                    preco = 1.20;
                    nomeProduto = "Cachorro Quente";
                    break;
                case 101:
                    preco = 1.30;
                    nomeProduto = "Bauru Simples";
                    break;
                case 102:
                    preco = 1.50;
                    nomeProduto = "Bauru com Ovo";
                    break;
                case 103:
                    preco = 1.20;
                    nomeProduto = "Hambúrguer";
                    break;
                case 104:
                    preco = 1.30;
                    nomeProduto = "Cheeseburguer";
                    break;
                case 105:
                    preco = 1.00;
                    nomeProduto = "Refrigerante";
                    break;
                default:
                    System.out.println("Código inválido!");
                    continue; // pula o restante do loop se código for inválido
            }

            double totalItem = preco * quantidade;
            System.out.printf("%s: %d x R$ %.2f = R$ %.2f\n", nomeProduto, quantidade, preco, totalItem);

            totalPedido += totalItem;

        } while (true);

        System.out.printf("\nTotal do pedido: R$ %.2f\n", totalPedido);
        scanner.close();
    }
}

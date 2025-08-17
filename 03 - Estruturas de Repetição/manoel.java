//25. O Sr. Manoel Joaquim possui uma grande loja de artigos de R$ 1,99, com cerca de 10
//caixas. Para agilizar o cálculo de quanto cada cliente deve pagar ele desenvolveu um tabela
//que contém o número de itens que o cliente comprou e ao lado o valor da conta. Desta forma
//a atendente do caixa precisa apenas contar quantos itens o cliente está levando e olhar na
//tabela de preços. Você foi contratado para desenvolver o programa que monta esta tabela de
//preços, que conterá os preços de 1 até 50 produtos, conforme o exemplo abaixo:
//• Lojas Quase Dois - Tabela de preços
//1 - R$ 1.99
//2 - R$ 3.98
//...
//50 - R$ 99.50

public class manoel {
    public static void main(String[] args) {
        System.out.println("Lojas Quase Dois - Tabela de Preços");
        
        int quantidade = 1; // Inicia com 1 item

        while (quantidade <= 50) {
            double preco = quantidade * 1.99;
            System.out.printf("%2d - R$ %.2f\n", quantidade, preco);
            quantidade++; // Incrementa a quantidade
        }
    }
}

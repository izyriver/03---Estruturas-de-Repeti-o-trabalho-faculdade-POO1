//33. Faça um programa que receba o valor de uma dívida e mostre uma tabela com os seguintes
//dados: valor da dívida, valor dos juros, quantidade de parcelas e valor da parcela.
//• Os juros e a quantidade de parcelas seguem a tabela abaixo:
//Quantidade de Parcelas % de Juros sobre o valor inicial da dívida
//1 0
//3 10
//6 15
//9 20
//12 25

//Exemplo de saída do programa:
//Valor da Dívida Valor dos Juros Quantidade de Parcelas Valor da Parcela
//R$ 1.000,00 0 1 R$ 1.000,00
//R$ 1.100,00 100 3 R$ 366,00
//R$ 1.150,00 150 6 R$ 191,67

import java.util.Scanner;
import java.text.DecimalFormat;

public class Divida {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("R$ #,##0.00");

        // Entrada do valor da dívida
        System.out.print("Digite o valor da dívida: ");
        double valorDivida = scanner.nextDouble();

        // Quantidades de parcelas e seus respectivos juros
        int[] parcelas = {1, 3, 6, 9, 12};
        double[] juros = {0, 10, 15, 20, 25};

        // Cabeçalho da tabela
        System.out.printf("%-20s %-20s %-25s %-20s\n", 
            "Valor da Dívida", "Valor dos Juros", "Quantidade de Parcelas", "Valor da Parcela");

        // Laço for para montar a tabela
        for (int i = 0; i < parcelas.length; i++) {
            int qtdParcelas = parcelas[i];
            double percentualJuros = juros[i];

            double valorJuros = valorDivida * (percentualJuros / 100);
            double valorTotalComJuros = valorDivida + valorJuros;
            double valorParcela = valorTotalComJuros / qtdParcelas;

            System.out.printf("%-20s %-20s %-25d %-20s\n",
                df.format(valorTotalComJuros),
                df.format(valorJuros),
                qtdParcelas,
                df.format(valorParcela)
            );
        }

        scanner.close();
    }
}

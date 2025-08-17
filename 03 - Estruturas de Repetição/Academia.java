//30. Uma academia deseja fazer um senso entre seus clientes para descobrir o mais alto, o
//mais baixo, a mais gordo e o mais magro, para isto você deve fazer um programa que
//pergunte a cada um dos clientes da academia seu código, sua altura e seu peso. O final da
//digitação de dados deve ser dada quando o usuário digitar 0 (zero) no campo código. Ao
//encerrar o programa também deve ser informados os códigos e valores do clente mais alto,
//do mais baixo, do mais gordo e do mais magro, além da média das alturas e dos pesos dos
//clientes.

import java.util.Scanner;

public class Academia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int codigoMaisAlto = 0, codigoMaisBaixo = 0, codigoMaisGordo = 0, codigoMaisMagro = 0;
        double alturaMaisAlta = 0, alturaMaisBaixa = Double.MAX_VALUE;
        double pesoMaisGordo = 0, pesoMaisMagro = Double.MAX_VALUE;
        double somaAlturas = 0, somaPesos = 0;
        int count = 0;

        System.out.println("Digite os dados dos clientes (digite código 0 para encerrar):");

        for (int i = 0; i < 1000; i++) { // Limite arbitrário de 1000 clientes
            System.out.print("Código do cliente: ");
            int codigo = sc.nextInt();

            if (codigo == 0) {
                break; // Encerra a entrada de dados
            }

            System.out.print("Altura do cliente (em metros): ");
            double altura = sc.nextDouble();

            System.out.print("Peso do cliente (em kg): ");
            double peso = sc.nextDouble();

            // Atualiza somatórios
            somaAlturas += altura;
            somaPesos += peso;
            count++;

            // Verifica o mais alto
            if (altura > alturaMaisAlta) {
                alturaMaisAlta = altura;
                codigoMaisAlto = codigo;
            }

            // Verifica o mais baixo
            if (altura < alturaMaisBaixa) {
                alturaMaisBaixa = altura;
                codigoMaisBaixo = codigo;
            }

            // Verifica o mais gordo
            if (peso > pesoMaisGordo) {
                pesoMaisGordo = peso;
                codigoMaisGordo = codigo;
            }

            // Verifica o mais magro
            if (peso < pesoMaisMagro) {
                pesoMaisMagro = peso;
                codigoMaisMagro = codigo;
            }
        }

        if (count > 0) {
            System.out.println("\n--- Resultado do Senso ---");
            System.out.printf("Cliente mais alto: Código %d, Altura: %.2f m\n", codigoMaisAlto, alturaMaisAlta);
            System.out.printf("Cliente mais baixo: Código %d, Altura: %.2f m\n", codigoMaisBaixo, alturaMaisBaixa);
            System.out.printf("Cliente mais gordo: Código %d, Peso: %.2f kg\n", codigoMaisGordo, pesoMaisGordo);
            System.out.printf("Cliente mais magro: Código %d, Peso: %.2f kg\n", codigoMaisMagro, pesoMaisMagro);
            System.out.printf("Média das alturas: %.2f m\n", somaAlturas / count);
            System.out.printf("Média dos pesos: %.2f kg\n", somaPesos / count);
        } else {
            System.out.println("Nenhum cliente foi registrado.");
        }

        sc.close();
    }
}

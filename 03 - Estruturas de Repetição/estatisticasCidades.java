//32. Foi feita uma estatística em cinco cidades brasileiras para coletar dados sobre acidentes
//de trânsito. Foram obtidos os seguintes dados:
//a. Código da cidade;
//b. Número de veículos de passeio (em 1999);
//c. Número de acidentes de trânsito com vítimas (em 1999). Deseja-se saber:
//d. Qual o maior e menor índice de acidentes de transito e a que cidade pertence;
//e. Qual a média de veículos nas cinco cidades juntas;
//f. Qual a média de acidentes de trânsito nas cidades com menos de 2.000 veículos de passeio.

import java.util.Scanner;

public class estatisticasCidades {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int contador = 0;
        int codigoCidade, numVeiculos, numAcidentes;

        int maiorIndice = Integer.MIN_VALUE;
        int menorIndice = Integer.MAX_VALUE;
        int cidadeMaiorIndice = 0;
        int cidadeMenorIndice = 0;

        int somaVeiculos = 0;
        int somaAcidentesMenos2000 = 0;
        int contadorCidadesMenos2000 = 0;

        do {
            System.out.println("Cidade " + (contador + 1));
            System.out.print("Digite o código da cidade: ");
            codigoCidade = scanner.nextInt();

            System.out.print("Digite o número de veículos de passeio (em 1999): ");
            numVeiculos = scanner.nextInt();

            System.out.print("Digite o número de acidentes com vítimas (em 1999): ");
            numAcidentes = scanner.nextInt();

            // Atualiza soma total de veículos
            somaVeiculos += numVeiculos;

            // Verifica maior índice de acidentes
            if (numAcidentes > maiorIndice) {
                maiorIndice = numAcidentes;
                cidadeMaiorIndice = codigoCidade;
            }

            // Verifica menor índice de acidentes
            if (numAcidentes < menorIndice) {
                menorIndice = numAcidentes;
                cidadeMenorIndice = codigoCidade;
            }

            // Acidentes em cidades com menos de 2000 veículos
            if (numVeiculos < 2000) {
                somaAcidentesMenos2000 += numAcidentes;
                contadorCidadesMenos2000++;
            }

            contador++;

            System.out.println(); // Espaço entre entradas
        } while (contador < 5);

        // Cálculos finais
        double mediaVeiculos = somaVeiculos / 5.0;
        double mediaAcidentesMenos2000 = (contadorCidadesMenos2000 > 0)
            ? (double) somaAcidentesMenos2000 / contadorCidadesMenos2000
            : 0.0;

        // Saída
        System.out.println("=======================================");
        System.out.println("Maior índice de acidentes: " + maiorIndice + " (Cidade: " + cidadeMaiorIndice + ")");
        System.out.println("Menor índice de acidentes: " + menorIndice + " (Cidade: " + cidadeMenorIndice + ")");
        System.out.printf("Média de veículos nas 5 cidades: %.2f\n", mediaVeiculos);
        System.out.printf("Média de acidentes nas cidades com menos de 2000 veículos:", mediaAcidentesMenos2000);

        scanner.close();
    }
}

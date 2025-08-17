//• 36. Em uma eleição presidencial existem quatro candidatos. Os votos são informados por
//meio de código. Os códigos utilizados são:
//• 1 , 2, 3, 4 - Votos para os respectivos candidatos
//(você deve montar a tabela ex: 1  Jose/ 2- João/etc)
//5  Voto Nulo
//6  Voto em Branco

//Faça um programa que calcule e mostre:
//• O total de votos para cada candidato;
//• O total de votos nulos;
//• O total de votos em branco;
//• A percentagem de votos nulos sobre o total de votos;
//• A percentagem de votos em branco sobre o total de votos. Para finalizar o conjunto de votos
//tem-se o valor zero.

import java.util.Scanner;

public class eleicaoPresidencial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Tabela de candidatos
        String[] candidatos = {"1 - José", "2 - João", "3 - Maria", "4 - Ana"};
        System.out.println("=== Candidatos ===");
        for (String c : candidatos) {
            System.out.println(c);
        }
        System.out.println("5 - Voto Nulo");
        System.out.println("6 - Voto em Branco");
        System.out.println("Digite 0 para encerrar a votação.");

        // Contadores
        int[] votosCandidatos = new int[4]; // Índices 0 a 3 para candidatos 1 a 4
        int votosNulos = 0;
        int votosBrancos = 0;
        int totalVotos = 0;

        // Estrutura de repetição
        for (;;) {
            System.out.print("Digite o código do voto (0 para sair): ");
            int voto = scanner.nextInt();

             scanner.close();

            if (voto == 0) {
                break; // Encerra o loop
            }

            switch (voto) {
                case 1:
                case 2:
                case 3:
                case 4:
                    votosCandidatos[voto - 1]++;
                    totalVotos++;
                    break;
                case 5:
                    votosNulos++;
                    totalVotos++;
                    break;
                case 6:
                    votosBrancos++;
                    totalVotos++;
                    break;
                default:
                    System.out.println("Código inválido. Tente novamente.");
            }
        }
 
        // Resultados
        System.out.println("\n=== Resultados da Eleição ===");
        for (int i = 0; i < votosCandidatos.length; i++) {
            System.out.println(candidatos[i] + " => " + votosCandidatos[i] + " voto(s)");
        }

        System.out.println("Votos Nulos: " + votosNulos);
        System.out.println("Votos em Branco: " + votosBrancos);

        if (totalVotos > 0) {
            double percNulos = (votosNulos * 100.0) / totalVotos;
            double percBrancos = (votosBrancos * 100.0) / totalVotos;
            System.out.printf("Percentual de Votos Nulos: %.2f%%\n", percNulos);
            System.out.printf("Percentual de Votos em Branco: %.2f%%\n", percBrancos);
        } else {
            System.out.println("Nenhum voto registrado.");

            
        }

        scanner.close();
    }
}

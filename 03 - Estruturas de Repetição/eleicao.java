//22. Numa eleição existem três candidatos. Faça um programa que peça o número total de
//votantes. Peça para cada votante votar e ao final mostrar o número de votos de cada
//candidato.

import java.util.Scanner;

public class eleicao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int totalVotantes;
        int votosCandidato1 = 0;
        int votosCandidato2 = 0;
        int votosCandidato3 = 0;

        System.out.print("Digite o número total de votantes: ");
        totalVotantes = scanner.nextInt();

        int contador = 1;

        while (contador <= totalVotantes) {
            System.out.println("Votante #" + contador);
            System.out.println("Escolha o seu candidato:");
            System.out.println("1 - Candidato 1");
            System.out.println("2 - Candidato 2");
            System.out.println("3 - Candidato 3");
            System.out.print("Digite o número do candidato: ");
            int voto = scanner.nextInt();

            // Validação do voto
            if (voto == 1) {
                votosCandidato1++;
            } else if (voto == 2) {
                votosCandidato2++;
            } else if (voto == 3) {
                votosCandidato3++;
            } else {
                System.out.println("Voto inválido! Tente novamente.");
                continue; // Não avança o contador se o voto for inválido
            }

            contador++;
        }

        // Exibindo o resultado da eleição
        System.out.println("\nResultado da eleição:");
        System.out.println("Candidato 1: " + votosCandidato1 + " votos");
        System.out.println("Candidato 2: " + votosCandidato2 + " votos");
        System.out.println("Candidato 3: " + votosCandidato3 + " votos");

        scanner.close();
    }
}

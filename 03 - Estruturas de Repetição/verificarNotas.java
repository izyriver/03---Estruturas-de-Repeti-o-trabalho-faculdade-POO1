//37. Desenvolver um programa para verificar a nota do aluno em uma prova com 10
//questões, o programa deve perguntar ao aluno a resposta de cada questão e ao final
//comparar com o gabarito da prova e assim calcular o total de acertos e a nota (atribuir 1

//ponto por resposta certa). Após cada aluno utilizar o sistema deve ser feita uma pergunta se
//outro aluno vai utilizar o sistema. Após todos os alunos terem respondido informar:
//a. Maior e Menor Acerto;
//b. Total de Alunos que utilizaram o sistema;
//c. A Média das Notas da Turma.
//Gabarito da Prova:
//01  A
//02  B
//03  C
//04  D
//05  E
//06  E
//07  D
//08  C
//09  B
//10  A
//
//Após concluir isto você poderia incrementar o programa permitindo que o professor digite o
//gabarito da prova antes dos alunos usarem o programa.

import java.util.Scanner;

public class verificarNotas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        char[] gabarito = new char[10];
        System.out.println("Professor, deseja digitar o gabarito da prova? (S/N)");
        String opcaoGabarito = scanner.nextLine();

        // Gabarito padrão
        char[] gabaritoPadrao = {'A', 'B', 'C', 'D', 'E', 'E', 'D', 'C', 'B', 'A'};

        if (opcaoGabarito.equalsIgnoreCase("S")) {
            for (int i = 0; i < 10; i++) {
                System.out.print("Digite a resposta da questão " + (i + 1) + ": ");
                gabarito[i] = scanner.nextLine().toUpperCase().charAt(0);
            }
        } else {
            gabarito = gabaritoPadrao;
        }

        int totalAlunos = 0;
        int somaNotas = 0;
        int maiorAcerto = -1;
        int menorAcerto = 11; // máximo é 10

        String continuar = "S";

        while (continuar.equalsIgnoreCase("S")) {
            char[] respostasAluno = new char[10];
            int notaAluno = 0;

            System.out.println("\nResponda as 10 questões:");

            int i = 0;
            while (i < 10) {
                System.out.print("Questão " + (i + 1) + ": ");
                String resposta = scanner.nextLine().toUpperCase();

                if (resposta.length() == 1 && "ABCDE".contains(resposta)) {
                    respostasAluno[i] = resposta.charAt(0);
                    if (respostasAluno[i] == gabarito[i]) {
                        notaAluno++;
                    }
                    i++;
                } else {
                    System.out.println("Resposta inválida. Digite A, B, C, D ou E.");
                }
            }

            System.out.println("Nota do aluno: " + notaAluno);

            // Atualiza estatísticas
            somaNotas += notaAluno;
            totalAlunos++;

            if (notaAluno > maiorAcerto) {
                maiorAcerto = notaAluno;
            }

            if (notaAluno < menorAcerto) {
                menorAcerto = notaAluno;
            }

            System.out.println("Outro aluno vai utilizar o sistema? (S/N)");
            continuar = scanner.nextLine();
        }

        if (totalAlunos > 0) {
            double media = (double) somaNotas / totalAlunos;
            System.out.println("\n===== RESULTADOS FINAIS =====");
            System.out.println("Total de alunos: " + totalAlunos);
            System.out.println("Maior acerto: " + maiorAcerto);
            System.out.println("Menor acerto: " + menorAcerto);
            System.out.printf("Média da turma: %.2f\n", media);
        } else {
            System.out.println("Nenhum aluno utilizou o sistema.");
        }

        scanner.close();
    }
}

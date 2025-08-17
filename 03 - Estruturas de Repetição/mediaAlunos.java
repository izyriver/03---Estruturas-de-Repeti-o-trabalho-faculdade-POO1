//23. Faça um programa que calcule o número médio de alunos por turma. Para isto, peça a
//quantidade de turmas e a quantidade de alunos para cada turma. As turmas não podem ter
//mais de 40 alunos.

import java.util.Scanner;

public class mediaAlunos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numeroDeTurmas;
        int totalAlunos = 0;

        // Solicita a quantidade de turmas
        System.out.print("Digite o número de turmas: ");
        numeroDeTurmas = scanner.nextInt();

        int contador = 1;

        do {
            int alunosNaTurma;

            // Solicita a quantidade de alunos por turma com validação
            do {
                System.out.print("Digite o número de alunos da turma " + contador + " (máximo 40): ");
                alunosNaTurma = scanner.nextInt();

                if (alunosNaTurma > 40) {
                    System.out.println("Erro: A turma não pode ter mais de 40 alunos.");
                }

            } while (alunosNaTurma > 40);

            totalAlunos += alunosNaTurma;
            contador++;

        } while (contador <= numeroDeTurmas);

        double media = (double) totalAlunos / numeroDeTurmas;
        System.out.println("Média de alunos por turma: " + media);

        scanner.close();
    }
}

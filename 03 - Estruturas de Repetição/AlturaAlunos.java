//31. Faça um programa que leia dez conjuntos de dois valores, o primeiro representando o
//número do aluno e o segundo representando a sua altura em centímetros. Encontre o aluno
//mais alto e o mais baixo. Mostre o número do aluno mais alto e o número do aluno mais
//baixo, junto com suas alturas.

import java.util.Scanner;

public class AlturaAlunos  {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int contador = 0;
        int numeroAluno, alunoMaisAlto = 0, alunoMaisBaixo = 0;
        int altura, maiorAltura = 0, menorAltura = 0;

        while (contador < 10) {
            System.out.print("Digite o número do aluno " + (contador + 1) + ": ");
            numeroAluno = scanner.nextInt();

            System.out.print("Digite a altura do aluno (em cm): ");
            altura = scanner.nextInt();

            if (contador == 0) {
                // Inicializa os valores com o primeiro aluno
                maiorAltura = altura;
                menorAltura = altura;
                alunoMaisAlto = numeroAluno;
                alunoMaisBaixo = numeroAluno;
            } else {
                if (altura > maiorAltura) {
                    maiorAltura = altura;
                    alunoMaisAlto = numeroAluno;
                }
                if (altura < menorAltura) {
                    menorAltura = altura;
                    alunoMaisBaixo = numeroAluno;
                }
            }

            contador++;
            System.out.println(); // Apenas para deixar o console mais limpo
        }

        System.out.println("Aluno mais alto: Número " + alunoMaisAlto + " com altura de " + maiorAltura + " cm.");
        System.out.println("Aluno mais baixo: Número " + alunoMaisBaixo + " com altura de " + menorAltura + " cm.");

        scanner.close();
    }
}

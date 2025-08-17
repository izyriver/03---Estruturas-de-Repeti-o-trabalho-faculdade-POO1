//3. Faça um programa que leia e valide as seguintes informações:
//a. Nome: maior que 3 caracteres;
//b. Idade: entre 0 e 150;
//c. Salário: maior que zero;
//d. Sexo: 'f' ou 'm';
//e. Estado Civil: 's', 'c', 'v', 'd';

import java.util.Scanner;

public class validacao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String nome;
        int idade;
        double salario;
        char sexo;
        char estadoCivil;

        // Validação do nome
        for (;;) {
            System.out.print("Digite o nome (mais de 3 caracteres): ");
            nome = scanner.nextLine();
            if (nome.length() > 3) {
                break;
            } else {
                System.out.println("Nome inválido. Deve ter mais de 3 caracteres.");
            }
            scanner.close();
        }

        // Validação da idade
        for (;;) {
            System.out.print("Digite a idade (entre 0 e 150): ");
            idade = scanner.nextInt();
            if (idade >= 0 && idade <= 150) {
                break;
            } else {
                System.out.println("Idade inválida. Deve estar entre 0 e 150.");
            }
        }

        // Validação do salário
        for (;;) {
            System.out.print("Digite o salário (maior que 0): ");
            salario = scanner.nextDouble();
            if (salario > 0) {
                break;
            } else {
                System.out.println("Salário inválido. Deve ser maior que 0.");
            }
        }

        // Limpar o buffer do scanner
        scanner.nextLine();

        // Validação do sexo
        for (;;) {
            System.out.print("Digite o sexo ('f' ou 'm'): ");
            sexo = scanner.nextLine().toLowerCase().charAt(0);
            if (sexo == 'f' || sexo == 'm') {
                break;
            } else {
                System.out.println("Sexo inválido. Deve ser 'f' ou 'm'.");
            }
        }

        // Validação do estado civil
        for (;;) {
            System.out.print("Digite o estado civil ('s', 'c', 'v', 'd'): ");
            estadoCivil = scanner.nextLine().toLowerCase().charAt(0);
            if (estadoCivil == 's' || estadoCivil == 'c' || estadoCivil == 'v' || estadoCivil == 'd') {
                break;
            } else {
                System.out.println("Estado civil inválido. Deve ser 's', 'c', 'v' ou 'd'.");
            }
        }

        // Exibindo os dados validados
        System.out.println("\n--- Dados Validados ---");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Salário: " + salario);
        System.out.println("Sexo: " + sexo);
        System.out.println("Estado Civil: " + estadoCivil);
        
        scanner.close();
    }
}

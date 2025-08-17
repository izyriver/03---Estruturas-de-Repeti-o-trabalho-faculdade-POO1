//2. Faça um programa que leia um nome de usuário e a sua senha e não aceite a senha igual ao
//nome do usuário, mostrando uma mensagem de erro e voltando a pedir as informações.

import java.util.Scanner;

public class nomeESenha {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String usuario;
        String senha;

        System.out.println("Cadastro de Usuário");

        System.out.print("Digite o nome de usuário: ");
        usuario = scanner.nextLine();

        System.out.print("Digite a senha: ");
        senha = scanner.nextLine();

        while (senha.equals(usuario)) {
            System.out.println("Erro: A senha não pode ser igual ao nome de usuário.");
            System.out.println("Por favor, tente novamente.");

            System.out.print("Digite o nome de usuário: ");
            usuario = scanner.nextLine();

            System.out.print("Digite a senha: ");
            senha = scanner.nextLine();
        }

        System.out.println("Usuário e senha cadastrados com sucesso!");
        
        scanner.close();
    }
}

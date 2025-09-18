package projeto_a3;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Pessoa> cadastro = new ArrayList<>();

        int opcao;
        do {
            System.out.println("\n=== Sistema de Cadastro ===");
            System.out.println("1 - Cadastrar Aluno");
            System.out.println("2 - Cadastrar Professor");
            System.out.println("3 - Listar Pessoas");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // consumir quebra de linha

            switch (opcao) {
                case 1 -> {
                    System.out.print("Nome do aluno: ");
                    String nome = sc.nextLine();
                    System.out.print("Idade: ");
                    int idade = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Matrícula: ");
                    String matricula = sc.nextLine();
                    System.out.print("Nota: ");
                    double nota = sc.nextDouble();
                    sc.nextLine();

                    cadastro.add(new Aluno(nome, idade, matricula, nota));
                    System.out.println("Aluno cadastrado com sucesso!");
                }
                case 2 -> {
                    System.out.print("Nome do professor: ");
                    String nome = sc.nextLine();
                    System.out.print("Idade: ");
                    int idade = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Disciplina: ");
                    String disciplina = sc.nextLine();

                    cadastro.add(new Professor(nome, idade, disciplina));
                    System.out.println("Professor cadastrado com sucesso!");
                }
                case 3 -> {
                    System.out.println("\n--- Lista de Pessoas ---");
                    for (Pessoa p : cadastro) {
                        System.out.println(p.getDescricao());
                    }
                }
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}


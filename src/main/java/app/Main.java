package app;

import model.*;
import service.EscolaService;
import exception.MatriculaException;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Classe principal - menu console.
 */
public class Main {
    private static final EscolaService service = new EscolaService();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean sair = false;
        while (!sair) {
            mostrarMenu();
            try {
                // Usa nextLine() e depois converte para evitar problemas com nextInt()
                int opc = Integer.parseInt(sc.nextLine()); 
                switch (opc) {
                    case 1 -> cadastrarAluno();
                    case 2 -> cadastrarProfessor();
                    case 3 -> cadastrarDisciplina();
                    case 4 -> criarTurma();
                    case 5 -> listarTudo();
                    case 6 -> matricularAluno();
                    case 7 -> lancarNota();
                    case 0 -> { sair = true; System.out.println("Saindo..."); }
                    default -> System.out.println("Opção inválida.");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Entrada inválida: digite um número. Erro: " + ex.getMessage());
            } catch (Exception ex) {
                // captura inesperados (boa prática para não travar o menu)
                System.out.println("Ocorreu um erro: " + ex.getMessage());
            }
        }
        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n=== Sistema de Controle de Turmas ===");
        System.out.println("1 - Cadastrar Aluno");
        System.out.println("2 - Cadastrar Professor");
        System.out.println("3 - Cadastrar Disciplina");
        System.out.println("4 - Criar Turma");
        System.out.println("5 - Listar tudo");
        System.out.println("6 - Matricular Aluno em Turma");
        System.out.println("7 - Lançar nota (Avaliacao)");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
    }

    private static void cadastrarAluno() {
        System.out.print("Nome do aluno: ");
        String nome = sc.nextLine();
        Aluno a = service.cadastrarAluno(nome);
        System.out.println("Aluno cadastrado: " + a);
    }

    private static void cadastrarProfessor() {
        System.out.print("Nome do professor: ");
        String nome = sc.nextLine();
        Professor p = service.cadastrarProfessor(nome);
        System.out.println("Professor cadastrado: " + p);
    }

    private static void cadastrarDisciplina() {
        System.out.print("Nome da disciplina: ");
        String nome = sc.nextLine();
        Disciplina d = service.cadastrarDisciplina(nome);
        System.out.println("Disciplina cadastrada: " + d);
    }

    private static void criarTurma() {
        try {
            System.out.println("Escolha disciplina (id):");
            service.listarDisciplinas().forEach(System.out::println);
            System.out.print("ID da Disciplina: ");
            int idDisc = Integer.parseInt(sc.nextLine());

            System.out.println("Escolha professor (id):");
            service.listarProfessores().forEach(System.out::println);
            System.out.print("ID do Professor: ");
            int idProf = Integer.parseInt(sc.nextLine());

            System.out.print("Capacidade da turma: ");
            int cap = Integer.parseInt(sc.nextLine());

            Disciplina d = service.listarDisciplinas().stream().filter(x -> x.getId() == idDisc).findFirst()
                    .orElse(null);
            Professor p = service.listarProfessores().stream().filter(x -> x.getId() == idProf).findFirst()
                    .orElse(null);

            if (d == null || p == null) {
                System.out.println("Disciplina ou professor inválido(s).");
                return;
            }

            Turma t = service.criarTurma(d, p, cap);
            System.out.println("Turma criada: " + t);
        } catch (NumberFormatException ex) {
            System.out.println("Entrada inválida ao criar turma: " + ex.getMessage());
        }
    }

    private static void listarTudo() {
        System.out.println("\n--- Alunos ---");
        service.listarAlunos().forEach(System.out::println);
        System.out.println("\n--- Professores ---");
        service.listarProfessores().forEach(System.out::println);
        System.out.println("\n--- Disciplinas ---");
        service.listarDisciplinas().forEach(System.out::println);
        System.out.println("\n--- Turmas ---");
        service.listarTurmas().forEach(t -> {
            System.out.println(t);
            System.out.println("  Alunos:");
            t.getAlunos().forEach(a -> System.out.println("    " + a));
            System.out.println("  Avaliações:");
            t.getAvaliacoes().forEach(av -> System.out.println("    " + av));
        });
    }

    private static void matricularAluno() {
        try {
            System.out.println("Alunos:");
            service.listarAlunos().forEach(System.out::println);
            System.out.print("ID do aluno a matricular: ");
            int idAluno = Integer.parseInt(sc.nextLine());

            System.out.println("Turmas:");
            service.listarTurmas().forEach(System.out::println);
            System.out.print("ID da turma: ");
            int idTurma = Integer.parseInt(sc.nextLine());

            // bloco try/catch que lida com MatriculaException
            try {
                service.matricularAlunoEmTurma(idAluno, idTurma);
                System.out.println("Matrícula realizada com sucesso.");
            } catch (MatriculaException me) {
                System.out.println("Falha na matrícula: " + me.getMessage());
            }
        } catch (NumberFormatException ex) {
            System.out.println("Entrada inválida: " + ex.getMessage());
        }
    }

    private static void lancarNota() {
        try {
            System.out.println("Alunos:");
            service.listarAlunos().forEach(System.out::println);
            System.out.print("ID do aluno: ");
            int idAluno = Integer.parseInt(sc.nextLine());

            System.out.println("Turmas:");
            service.listarTurmas().forEach(System.out::println);
            System.out.print("ID da turma: ");
            int idTurma = Integer.parseInt(sc.nextLine());

            System.out.print("Nota (0.0 - 10.0): ");
            double nota = Double.parseDouble(sc.nextLine());

            // validação simples
            if (nota < 0.0 || nota > 10.0) {
                System.out.println("Nota inválida. Deve ser entre 0 e 10.");
                return;
            }

            try {
                service.lancarNota(idAluno, idTurma, nota);
                System.out.println("Nota lançada com sucesso.");
            } catch (MatriculaException me) {
                System.out.println("Erro ao lançar nota: " + me.getMessage());
            }
        } catch (NumberFormatException ex) {
            System.out.println("Entrada inválida: " + ex.getMessage());
        }
    }
}

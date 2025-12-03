package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa uma turma: tem disciplina, professor, capacidade, lista de alunos e avaliações.
 */
public class Turma {
    private static int contador = 1;
    private final int id;
    private final Disciplina disciplina;
    private final Professor professor;
    private final int capacidade;
    private final List<Aluno> alunos;
    private final List<Avaliacao> avaliacoes;

    public Turma(Disciplina disciplina, Professor professor, int capacidade) {
        this.id = contador++;
        this.disciplina = disciplina;
        this.professor = professor;
        this.capacidade = capacidade;
        this.alunos = new ArrayList<>();
        this.avaliacoes = new ArrayList<>();
    }

    public int getId() { return id; }
    public Disciplina getDisciplina() { return disciplina; }
    public Professor getProfessor() { return professor; }
    public int getCapacidade() { return capacidade; }
    public List<Aluno> getAlunos() { return alunos; }
    public List<Avaliacao> getAvaliacoes() { return avaliacoes; }

    public boolean estaCheia() {
        return alunos.size() >= capacidade;
    }

    public void matricular(Aluno aluno) {
        alunos.add(aluno);
    }

    public void adicionarAvaliacao(Avaliacao a) {
        avaliacoes.add(a);
    }

    @Override
    public String toString() {
        return String.format("Turma[%d] %s - Prof: %s - Capacidade: %d - Matriculados: %d",
                id, disciplina.getNome(), professor.getNome(), capacidade, alunos.size());
    }
}

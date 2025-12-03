package model;

/**
 * Representa uma avaliação (nota) de um aluno em uma disciplina.
 */
public class Avaliacao {
    private static int contador = 1;
    private final int id;
    private final Aluno aluno;
    private final Disciplina disciplina;
    private double nota;

    public Avaliacao(Aluno aluno, Disciplina disciplina, double nota) {
        this.id = contador++;
        this.aluno = aluno;
        this.disciplina = disciplina;
        this.nota = nota;
    }

    public int getId() { return id; }
    public Aluno getAluno() { return aluno; }
    public Disciplina getDisciplina() { return disciplina; }
    public double getNota() { return nota; }
    public void setNota(double nota) { this.nota = nota; }

    @Override
    public String toString() {
        return String.format("Avaliacao[%d] - Aluno: %s - Disciplina: %s - Nota: %.2f",
                id, aluno.getNome(), disciplina.getNome(), nota);
    }
}

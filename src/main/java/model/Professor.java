package model;

/**
 * Representa um professor.
 */
public class Professor {
    private static int contador = 1;
    private final int id;
    private String nome;

    public Professor(String nome) {
        this.id = contador++;
        this.nome = nome;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    @Override
    public String toString() {
        return String.format("[%d] %s", id, nome);
    }
}

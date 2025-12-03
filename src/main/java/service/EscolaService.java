package service;

import model.*;
import exception.MatriculaException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Serviço que mantém listas e operações principais.
 */
public class EscolaService {
    private final List<Aluno> alunos = new ArrayList<>();
    private final List<Professor> professores = new ArrayList<>();
    private final List<Disciplina> disciplinas = new ArrayList<>();
    private final List<Turma> turmas = new ArrayList<>();

    // --- CRUD simples (apenas criação/listagem para o exercício) ---
    public Aluno cadastrarAluno(String nome) {
        Aluno a = new Aluno(nome);
        alunos.add(a);
        return a;
    }

    public Professor cadastrarProfessor(String nome) {
        Professor p = new Professor(nome);
        professores.add(p);
        return p;
    }

    public Disciplina cadastrarDisciplina(String nome) {
        Disciplina d = new Disciplina(nome);
        disciplinas.add(d);
        return d;
    }

    public Turma criarTurma(Disciplina d, Professor p, int capacidade) {
        Turma t = new Turma(d, p, capacidade);
        turmas.add(t);
        return t;
    }

    public List<Aluno> listarAlunos() { return alunos; }
    public List<Professor> listarProfessores() { return professores; }
    public List<Disciplina> listarDisciplinas() { return disciplinas; }
    public List<Turma> listarTurmas() { return turmas; }

    // encontrar por id (opcional)
    public Optional<Aluno> buscarAlunoPorId(int id) {
        return alunos.stream().filter(a -> a.getId() == id).findFirst();
    }

    public Optional<Turma> buscarTurmaPorId(int id) {
        return turmas.stream().filter(t -> t.getId() == id).findFirst();
    }

    /**
     * Matricula com verificação de capacidade. Lança MatriculaException se não houver vaga.
     */
    public void matricularAlunoEmTurma(int alunoId, int turmaId) throws MatriculaException {
        Aluno aluno = buscarAlunoPorId(alunoId)
                .orElseThrow(() -> new MatriculaException("Aluno não encontrado: id " + alunoId));
        Turma turma = buscarTurmaPorId(turmaId)
                .orElseThrow(() -> new MatriculaException("Turma não encontrada: id " + turmaId));

        if (turma.estaCheia()) {
            throw new MatriculaException("Turma cheia. Não é possível matricular o aluno " + aluno.getNome());
        }
        // evita matricular duplicado (opcional)
        if (turma.getAlunos().stream().anyMatch(a -> a.getId() == aluno.getId())) {
            throw new MatriculaException("Aluno já matriculado nessa turma.");
        }
        turma.matricular(aluno);
    }

    /**
     * Lança nota (cria Avaliacao e anexa à turma).
     */
    public void lancarNota(int alunoId, int turmaId, double nota) throws MatriculaException {
        Turma turma = buscarTurmaPorId(turmaId)
                .orElseThrow(() -> new MatriculaException("Turma não encontrada: id " + turmaId));
        Aluno aluno = buscarAlunoPorId(alunoId)
                .orElseThrow(() -> new MatriculaException("Aluno não encontrado: id " + alunoId));
        // verifica se aluno está matriculado
        boolean matriculado = turma.getAlunos().stream().anyMatch(a -> a.getId() == alunoId);
        if (!matriculado) {
            throw new MatriculaException("Aluno não matriculado nessa turma.");
        }
        Avaliacao av = new Avaliacao(aluno, turma.getDisciplina(), nota);
        turma.adicionarAvaliacao(av);
    }
}

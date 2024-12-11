package Os.Maiores;

import java.util.ArrayList;

public class Aula {
    private static int contadorID = 0; // Contador estático para gerar IDs únicos automaticamente
    private int idAula; // ID único para cada aula
    public Horario horario;
    public Professor professor;
    private String nome;
    private String descricao;
    private String intensidade;
    private int limiteParticipantes;
    private ArrayList<Aluno> alunosInscritos;

    public Aula(Horario horario, Professor professor, String nome, String descricao, String intensidade, int limiteParticipantes) {
        this.idAula = ++contadorID; // Incrementa o contador e atribui o novo ID
        this.horario = horario;
        this.professor = professor;
        this.nome = nome;
        this.descricao = descricao;
        this.intensidade = intensidade;
        this.limiteParticipantes = limiteParticipantes;
        this.alunosInscritos = new ArrayList<>();
    }

    public Horario getHorario() {
        return horario;
    }

    public Professor getProfessor() {
        return professor;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getIntensidade() {
        return intensidade;
    }

    public int getLimiteParticipantes() {
        return limiteParticipantes;
    }

    public void inicializarAulas() {

    }

    // Mét0do para adicionar aluno
    public void adicionarAluno(Aluno aluno) {
        alunosInscritos.add(aluno);
    }

    //Mét0do para remover aluno
    public boolean removerAluno(Aluno aluno) {
        return alunosInscritos.remove(aluno);
    }

    // Mét0do para obter a lista de alunos
    public ArrayList<Aluno> getAlunosInscritos() {
        return alunosInscritos;
    }

    public void menuAula(){

    }
}

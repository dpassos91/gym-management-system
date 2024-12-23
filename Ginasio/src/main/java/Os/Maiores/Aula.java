package Os.Maiores;

import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Locale;

public class Aula {
    private static int contadorID = 0; // Contador estático para gerar IDs únicos automaticamente
    private String idAula; // ID único para cada aula
    public Horario horario;
    public Professor professor;
    public TipoAula tipoAula;
    private int limiteParticipantes;
    private ArrayList<Aluno> alunosInscritos;
    private GestaoGinasio gestaoGinasio;

    public Aula(GestaoGinasio gestaoGinasio, Horario horario, TipoAula tipoAula, String IDProf, int limiteParticipantes) {
        this.horario = horario;

        Utilizador utilizador = gestaoGinasio.encontrarUtilizadorPorID(IDProf);
        if (utilizador instanceof Professor) {
            this.professor = (Professor) utilizador;  // Cast seguro após a verificação
        } //else {
        // throw new IllegalArgumentException("Nenhum professor encontrado com o ID fornecido ou o utilizador não é um professor");
        //}

        this.tipoAula = tipoAula;
        this.limiteParticipantes = limiteParticipantes;
        this.alunosInscritos = new ArrayList<>();
        this.gestaoGinasio = gestaoGinasio;
        this.idAula = gerarIdAula();
    }

    private String gerarIdAula() {
        contadorID++; // Incrementa o contador a cada nova instância
        return String.format("L%03d", contadorID);
    }

    public boolean inscreverAluno(String ID) {
        if (alunosInscritos.size() < limiteParticipantes) {
            Utilizador utilizador = gestaoGinasio.encontrarUtilizadorPorID(ID);
            if (utilizador instanceof Aluno) { // Verificar se o utilizador é realmente um Aluno
                Aluno aluno = (Aluno) utilizador; // Cast seguro após verificar com instanceof
                if (!alunosInscritos.contains(aluno)) {
                    alunosInscritos.add(aluno); // Adicionar o Aluno à lista
                    System.out.println("Inscrição efectuada com sucesso!");
                    return true; // Inscrição bem-sucedida
                }
            }
        }
        System.out.println("Não é possível realizar a inscrição nesta aula.");
        return false; // Falha na inscrição
    }

    public Horario getHorario() {
        return horario;
    }

    public Professor getProfessor() {
        return professor;
    }

    public int getLimiteParticipantes() {
        return limiteParticipantes;
    }

    public String getIDAula() {
        return idAula;
    }

    public TipoAula getTipoAula() {
        return tipoAula;
    }

    // Mét0do para obter a lista de alunos
    public ArrayList<Aluno> getAlunosInscritos() {
        return alunosInscritos;
    }

    //????????????????????????????????
    public void inicializarAulas() {
    }

    public void setLimiteParticipantes(int limiteParticipantes) {
        this.limiteParticipantes = limiteParticipantes;
    }

    // Mét0do para adicionar aluno
    public void adicionarAluno(Aluno aluno) {
        alunosInscritos.add(aluno);
    }

    //Mét0do para remover aluno
    public boolean removerAluno(Aluno aluno) {
        return alunosInscritos.remove(aluno);
    }

    //???????????????????
    public void menuAula() {
    }

    public static String formatarDiaSemana(String dia) {
        String[] palavras = dia.split("-"); // Divide o nome em palavras, assumindo que podem usar hífen no futuro
        StringBuilder diaFormatado = new StringBuilder();
        for (String palavra : palavras) {
            if (diaFormatado.length() > 0) {
                diaFormatado.append("-"); // Adiciona hífen entre as palavras, se necessário
            }
            // Capitaliza a primeira letra de cada palavra
            diaFormatado.append(Character.toUpperCase(palavra.charAt(0))).append(palavra.substring(1).toLowerCase());
        }
        return diaFormatado.toString();
    }

    @Override
    public String toString() {
        return String.format("ID: %s, Aula: %s, Dia: %s, Horário: %s - %s, Capacidade: %d, Professor: %s, Descrição: %s, Intensidade: %s",
                getIDAula(),
                tipoAula.getNomeAula(),
                formatarDiaSemana(horario.getDiaSemana().getDisplayName(TextStyle.FULL, new Locale("pt", "PT"))),
                horario.getHoraInicio(),
                horario.getHoraFim(),
                getLimiteParticipantes() - alunosInscritos.size(),
                professor.getNome(),
                tipoAula.getDescricaoAula(),
                tipoAula.getIntensidadeAula());
    }

}

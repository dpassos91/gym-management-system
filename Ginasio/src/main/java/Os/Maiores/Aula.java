package Os.Maiores;

import lombok.Getter;
import lombok.Setter;
import org.json.JSONObject;

import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Aula {
    private static int contadorID = 0; // Contador estático para gerar IDs únicos automaticamente
    private String idAula; // ID único para cada aula
    // Getter para horário
    @Getter
    public Horario horario;
    // Getter para professor
    @Getter
    public Professor professor;
    // Getter para tipo de aula
    @Getter
    public TipoAula tipoAula;
    // Setter para limite de participantes
    // A REVER SE PRECISAMOS DISTO AQUI
    // Getter para limite de participantes
    @Setter
    @Getter
    private int limiteParticipantes;
    private final ArrayList<Aluno> alunosInscritos;
    private final GestaoGinasio gestaoGinasio;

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

    public Aula(JSONObject jsonObject, Scanner sc) {
        super();

    }

    // Mét0do para gerar um ID de aula
    private String gerarIdAula() {
        contadorID++; // Incrementa o contador a cada nova instância
        return String.format("L%03d", contadorID);
    }

    // Getter para ID de aula
    public String getIDAula() {
        return idAula;
    }

    // Mét0do seguro para acesso à lista de alunos inscritos (apenas por Recepcionista e Professor)
    public List<Aluno> getAlunosInscritos(Utilizador utilizador) {
        if (utilizador instanceof Recepcionista || utilizador instanceof Professor) {
            return new ArrayList<>(alunosInscritos); // Retorna uma cópia para proteger a lista original
        }
        return null;
    }

    //TODO
    // ????????????????????????????????
    // A REVER SE PRECISAMOS DISTO AQUI
    public void inicializarAulas() {
    }

    // Mét0do para inscrever um aluno
    public boolean inscreverAluno(String ID) {
        if (alunosInscritos.size() < limiteParticipantes) {
            Utilizador utilizador = gestaoGinasio.encontrarUtilizadorPorID(ID);
            if (utilizador instanceof Aluno aluno) { // Verificar se o utilizador é realmente um Aluno
                // Cast seguro após verificar com instanceof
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

    // Mét0do para adicionar aluno à lista de inscritos
    //public void adicionarAluno(Aluno aluno) {
    // alunosInscritos.add(aluno);
    // }
    // ACHO QUE O INSCREVER ALUNO É MAIS COMPLETO

    // Mét0do para remover aluno da lista de inscritos
    // A REVER SE PRECISAMOS DISTO AQUI
    public boolean removerAluno(Aluno aluno) {
        return alunosInscritos.remove(aluno);
    }

    //TODO
    // ???????????????????
    // A REVER SE PRECISAMOS DISTO AQUI
    public void menuAula() {
    }

    // Mét0do para formatar o dia da semana com upper case nas duas palavras ("Segunda-Feira", ...)
    public static String formatarDiaSemana(String dia) {
        String[] palavras = dia.split("-"); // Divide o nome em palavras, assumindo que podem usar hífen no futuro
        StringBuilder diaFormatado = new StringBuilder();
        for (String palavra : palavras) {
            if (!diaFormatado.isEmpty()) {
                diaFormatado.append("-"); // Adiciona hífen entre as palavras, se necessário
            }
            // Capitaliza a primeira letra de cada palavra
            diaFormatado.append(Character.toUpperCase(palavra.charAt(0))).append(palavra.substring(1).toLowerCase());
        }
        return diaFormatado.toString();
    }

    // Mét0do toString para apresentação de dados de aulas (usado na consulta geral de aulas por Recepcionista + Prof)
    @Override
    public String toString() {
        return String.format("ID: %s, Aula: %s, Dia: %s, Horário: %s - %s, Capacidade: %d, Professor: %s, Descrição: %s, Intensidade: %s",
                getIDAula(),
                tipoAula.getNomeAula(),
                formatarDiaSemana(horario.getDiaSemana().getDisplayName(TextStyle.FULL, Locale.forLanguageTag("pt-PT"))),
                horario.getHoraInicio(),
                horario.getHoraFim(),
                getLimiteParticipantes(),// - alunosInscritos.size(),
                professor.getNome(),
                tipoAula.getDescricaoAula(),
                tipoAula.getIntensidadeAula());
    }

}


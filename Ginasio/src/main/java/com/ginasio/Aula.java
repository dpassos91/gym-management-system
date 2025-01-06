package com.ginasio;

import lombok.Getter;
import lombok.Setter;
import org.json.JSONArray;
import org.json.JSONObject;

import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import static com.ginasio.Horario.formatarDiaSemana;

public class Aula {
    private static int contadorID = 0; // Contador estático para gerar IDs únicos automaticamente
    private String idAula; // ID único para cada aula
    // Getter e Setter para horário
    @Getter
    @Setter
    public Horario horario;
    // Getter e Setter para professor
    @Getter
    @Setter
    public Professor professor;
    // Getter e Setter para tipo de aula
    @Getter
    @Setter
    public TipoAula tipoAula;
    // Getter e Setter para limite de participantes
    @Setter
    @Getter
    private int limiteParticipantes;
    // Getter para alunos inscritos
    @Getter
    protected final ArrayList<Aluno> alunosInscritos = new ArrayList<>();

    //TODO
    // Porque mantemos aqui os dois construtores?
    public Aula(Horario horario, TipoAula tipoAula, Professor professor, int limiteParticipantes) {
        this.horario = horario;
        this.professor = professor;
        this.tipoAula = tipoAula;
        this.limiteParticipantes = limiteParticipantes;
        this.idAula = gerarIdAula();
    }

    public Aula(JSONObject jsonObject) {
        this.limiteParticipantes = jsonObject.getInt("capacidade");
        Horario horario = new Horario(jsonObject.getJSONObject("horario"));
        String profId = jsonObject.getString("professorId");
        Professor professor = null;
        for (Utilizador utilizador : Ginasio.getInstance().getUtilizadores().values()) {
            if (utilizador instanceof Professor prof) {
                if (prof.getId().equals(profId)) {
                    professor = (Professor) utilizador;
                    break;
                }
            }
        }

        assert professor != null;
        TipoAula tipoAula = new TipoAula(jsonObject.getJSONObject("tipoAula"));

        this.horario = horario;
        this.professor = professor;
        this.tipoAula = tipoAula;
        // optString Lê id a partir do ficheiro, e se não houver aplica o mét0do para gerar
        this.idAula = jsonObject.optString("idAula", gerarIdAula());

        if (jsonObject.has("alunos")) {
            JSONArray jsonArray = jsonObject.getJSONArray("alunos");
            List<Utilizador> users = new ArrayList<>(Ginasio.getInstance().getUtilizadores().values());
            for (Object object : jsonArray) {
                if (object instanceof JSONObject json) {
                    for (Utilizador utilizador : users) {
                        if (utilizador instanceof Aluno aluno && aluno.getId().equals(json.getString("id"))) {
                            if (aluno.getSubscricao() != null) {
                                alunosInscritos.add(aluno);
                            }
                        }
                    }
                } else {
                    throw new RuntimeException("Tipo não previsto");
                }
            }
        }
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
    public List<Aluno> getInscricoes() {
        Utilizador utilizador = Ginasio.getInstance().getUtilizadorActual();
        if (utilizador instanceof Recepcionista || utilizador instanceof Professor) {
            return new ArrayList<>(alunosInscritos); // Retorna uma cópia para proteger a lista original
        }
        return null;
    }

    // Mét0do para inscrever um aluno
    public boolean inscreverAluno(Aluno aluno) {
        if (alunosInscritos.size() < limiteParticipantes) {
            if (!alunosInscritos.contains(aluno)) {
                alunosInscritos.add(aluno); // Adicionar o Aluno à lista
                return true; // Inscrição bem-sucedida
            }
        }

        System.out.println("Não é possível realizar a inscrição nesta aula.");
        return false; // Falha na inscrição
    }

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

    @Override
    public String toString() {
        return "Aula: " + tipoAula.getNomeAula() + ", Horário: " + horario + ", Professor: " + professor.getNome()
                + ", Vagas disponíveis: " + (limiteParticipantes - alunosInscritos.size());
    }

    // Mét0do que devolve os detalhes de uma aula
    public String aulaDetalhes() {
        return String.format("ID: %s | Aula: %s, Dia: %s, Horário: %s - %s, Vagas disponíveis: %d, Professor: %s, Descrição: %s, Intensidade: %s",
                this.getIDAula(),
                this.getTipoAula().getNomeAula(),
                formatarDiaSemana(this.getHorario().getDiaSemana().getDisplayName(TextStyle.FULL, Locale.forLanguageTag("pt-PT"))),
                this.getHorario().getHoraInicio(),
                this.getHorario().getHoraFim(),
                (this.getLimiteParticipantes() - this.getAlunosInscritos().size()),
                this.getProfessor().getNome(),
                this.getTipoAula().getDescricaoAula(),
                this.getTipoAula().getIntensidadeAula());
    }

     /*@Override
    public String toString() {
        return "Aula{" +
                "idAula='" + idAula + '\'' +
                ", horario=" + horario +
                ", professor=" + professor +
                ", tipoAula=" + tipoAula +
                ", limiteParticipantes=" + limiteParticipantes +
                ", alunosInscritos=" + alunosInscritos +
                '}';
    }*/

    public JSONObject toJSONObject() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("idAula", this.idAula);

        // Adicionando o horário
        JSONObject horarioJson = new JSONObject();
        horarioJson.put("dia", this.horario.getDiaSemana()); // Supondo que você tenha um método getDia()
        horarioJson.put("inicio", this.horario.getHoraInicio().toString()); // Supondo que você tenha métodos para obter hora
        horarioJson.put("fim", this.horario.getHoraFim().toString());
        horarioJson.put("dataInicio", this.horario.getDataInicio().toString()); // Supondo que você tenha um método getDataInicio()
        horarioJson.put("dataFim", this.horario.getDataFim().toString()); // Supondo que você tenha um método getDataFim()
        jsonObject.put("horario", horarioJson);

        // Adicionando o tipo de aula
        JSONObject tipoAulaJson = new JSONObject();
        tipoAulaJson.put("nome", this.tipoAula.getNomeAula());
        tipoAulaJson.put("descricao", this.tipoAula.getDescricaoAula());
        tipoAulaJson.put("intensidade", this.tipoAula.getIntensidadeAula());
        jsonObject.put("tipoAula", tipoAulaJson);

        jsonObject.put("professorId", this.getProfessor().getId());
        jsonObject.put("capacidade", this.getLimiteParticipantes());

        // Adicionando alunos inscritos
        JSONArray alunosArray = new JSONArray();
        for (Aluno aluno : this.getInscricoes()) {
            //
            alunosArray.put(aluno.toJSONObject()); // Supondo que Aluno também tem um método toJSONObject()
        }
        jsonObject.put("alunos", alunosArray);

        return jsonObject;
    }

}


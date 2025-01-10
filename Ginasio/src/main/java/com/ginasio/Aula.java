package com.ginasio;

import lombok.Getter;
import lombok.Setter;
import org.json.JSONArray;
import org.json.JSONObject;

import java.time.format.TextStyle;
import java.util.*;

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
    //public String professorId;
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

    // Getter para mapa de presenças
    @Getter
    private final Map<Aluno, Boolean> presencas = new HashMap<>();

    public Aula(JSONObject jsonObject) {
        this.limiteParticipantes = jsonObject.getInt("capacidade");
        Horario horario = new Horario(jsonObject.getJSONObject("horario"));

        Professor professor = null;

        for(Utilizador utilizador : Ginasio.getInstance().getUtilizadores().values()){
            if(utilizador instanceof Professor prof){
                JSONObject profJSONObject = jsonObject.getJSONObject("professor");
                if(profJSONObject.getString("id").equals(prof.getId())){
                    professor = prof;
                    break;
                }
            }
        }

        // Assert para parar caso professor seja null
        Objects.requireNonNull(professor);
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
        if (jsonObject.has("presencas")) {
            JSONArray presencasArray = jsonObject.getJSONArray("presencas");
            for (int i = 0; i < presencasArray.length(); i++) {
                JSONObject presencaJson = presencasArray.getJSONObject(i);
                String alunoId = presencaJson.getString("alunoId");
                boolean presente = presencaJson.getBoolean("presente");
                for (Aluno aluno : alunosInscritos) {
                    if (aluno.getId().equals(alunoId)) {
                        presencas.put(aluno, presente);
                        break;
                    }
                }
            }
        }
    }

    // Mét0do para gerar um ID de aula
    public static String gerarIdAula() {
        contadorID++; // Incrementa o contador a cada nova instância
        return String.format("L%03d", contadorID);
    }

    // Getter para ID de aula
    public String getIDAula() {
        return idAula;
    }

    // Mét0do seguro para acesso à lista de alunos inscritos (apenas por Recepcionista e Professor)
    public List<Aluno> getInscricoes() {
//        Utilizador utilizador = Ginasio.getInstance().getUtilizadorActual();
//        if (utilizador instanceof Recepcionista || utilizador instanceof Professor) {
//            return new ArrayList<>(alunosInscritos); // Retorna uma cópia para proteger a lista original
//        }
//        return new ArrayList<>();
        return new ArrayList<>(alunosInscritos); // Retorna uma cópia para proteger a lista original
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
    public void removerAluno(Aluno aluno) {
        alunosInscritos.remove(aluno);
    }

    // Mét0do que devolve os detalhes de uma aula
    public String aulaDetalhes() {
        return String.format("ID: %s | Aula: %s, Dia: %s, Horário: %s - %s, Vagas disponíveis: %d, Professor: %s, Descrição: %s, Intensidade: %s",
                this.getIDAula(),
                this.getTipoAula().getNome(),
                formatarDiaSemana(this.getHorario().getDiaSemana().getDisplayName(TextStyle.FULL, Locale.forLanguageTag("pt-PT"))),
                this.getHorario().getHoraInicio(),
                this.getHorario().getHoraFim(),
                (this.getLimiteParticipantes() - this.getAlunosInscritos().size()),
                this.professor.getId(),
                this.getTipoAula().getDescricao(),
                this.getTipoAula().getIntensidade());
    }

    // Mét0do que regista a presença de um aluno específico numa aula
    public void assinalarPresenca(Aluno aluno, boolean presente) {
        if (alunosInscritos.contains(aluno)) {
            presencas.put(aluno, presente);
            System.out.println("Presença de " + aluno.getNome() + " registrada com sucesso.");
        } else {
            System.out.println("Erro: " + aluno.getNome() + " não está inscrito nesta aula.");
        }
    }

    // Mét0do que verifica se um aluno específico está presente numa aula
    public boolean verificarPresenca(Aluno aluno) {
        return presencas.getOrDefault(aluno, false);
    }

    // Mét0do que conta o número de presenças
    public int getNumeroPresencas() {
        return (int) presencas.values().stream().filter(presente -> presente).count();
    }

    // Mét0do que converte dados para JSONObject
    public JSONObject toJSONObject() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("idAula", this.idAula);

        // Adicionar horário
        JSONObject horarioJson = new JSONObject();
        horarioJson.put("dia", this.horario.getDiaSemana());
        horarioJson.put("inicio", this.horario.getHoraInicio().toString());
        horarioJson.put("fim", this.horario.getHoraFim().toString());
        horarioJson.put("dataInicio", this.horario.getDataInicio().toString());
        horarioJson.put("dataFim", this.horario.getDataFim().toString());
        jsonObject.put("horario", horarioJson);

        // Adicionar tipo de aula
        JSONObject tipoAulaJson = new JSONObject();
        tipoAulaJson.put("nome", this.tipoAula.getNome());
        tipoAulaJson.put("descricao", this.tipoAula.getDescricao());
        tipoAulaJson.put("intensidade", this.tipoAula.getIntensidade());
        jsonObject.put("tipoAula", tipoAulaJson);

        // Adicionar Professor
        JSONObject professorJson = new JSONObject();
        professorJson.put("nome", this.professor.getNome());
        professorJson.put("tipo", this.professor.getTipo());
        professorJson.put("id", this.professor.getId());
        professorJson.put("username", this.professor.getUsername());
        jsonObject.put("professor", professorJson);

        //jsonObject.put("professorId", this.getProfessorId());
        jsonObject.put("capacidade", this.getLimiteParticipantes());

        // Adicionar alunos inscritos
        JSONArray alunosArray = new JSONArray();
        for (Aluno aluno : this.getInscricoes()) {
            JSONObject alunoJson = new JSONObject();
            alunoJson.put("id", aluno.getId());
            alunoJson.put("nome", aluno.getNome());
            alunoJson.put("username", aluno.getUsername());
            alunoJson.put("subscricao", aluno.getSubscricao().getNome());
            alunoJson.put("tipo", aluno.getTipo());
            alunosArray.put(alunoJson);
        }
        jsonObject.put("alunos", alunosArray);

        JSONArray presencasArray = new JSONArray();
        for (Map.Entry<Aluno, Boolean> entry : presencas.entrySet()) {
            JSONObject presencaJson = new JSONObject();
            presencaJson.put("alunoId", entry.getKey().getId());
            presencaJson.put("presente", entry.getValue());
            presencasArray.put(presencaJson);
        }
        jsonObject.put("presencas", presencasArray);

        return jsonObject;
    }
}


package com.ginasio;

import lombok.Getter;
import lombok.Setter;
import org.json.JSONArray;
import org.json.JSONObject;

import java.time.format.TextStyle;
import java.util.*;

import static com.ginasio.Horario.formatarDiaSemana;

/**
 * <p><b>Representa uma aula agendada.</b></p>
 *
 * <p>Contém informações como:</p>
 * <ul>
 *   <li>Horário da aula;</li>
 *   <li>Professor responsável;</li>
 *   <li>Tipo de aula;</li>
 *   <li>Limite de participantes;</li>
 *   <li>Alunos inscritos;</li>
 *   <li>Registo de presenças.</li>
 * </ul>
 */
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

    /**
     * <p><b>Construtor para inicializar uma instância de Aula utilizando um <code>JSONObject</code>.</b></p>
     *
     * <p>Este mét0do analisa o objeto JSON fornecido para configurar as propriedades,
     * como o professor, horário, tipo de aula, a lista de alunos inscritos e as suas
     * presenças.</p>
     *
     * <p><b>Parâmetros:</b></p>
     * <ul>
     *   <li>
     *     <code>jsonObject</code>: O objeto JSON contendo os detalhes da aula, incluindo
     *     a capacidade, horário, professor, tipo de aula, alunos e informações de presenças.
     *     As chaves esperadas incluem:
     *     <ul>
     *       <li><code>"capacidade"</code> (int): A capacidade máxima de alunos na aula.</li>
     *       <li><code>"horario"</code> (<code>JSONObject</code>): O horário da aula.</li>
     *       <li><code>"professor"</code> (<code>JSONObject</code>): O professor responsável pela aula.</li>
     *       <li><code>"tipoAula"</code> (<code>JSONObject</code>): O tipo da aula.</li>
     *       <li><code>"idAula"</code> (String, opcional): O identificador único da aula.</li>
     *       <li><code>"alunos"</code> (<code>JSONArray</code>, opcional): A lista de alunos inscritos.</li>
     *       <li><code>"presencas"</code> (<code>JSONArray</code>, opcional): A lista de presenças dos alunos.</li>
     *     </ul>
     *   </li>
     * </ul>
     */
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

    /**
     * <p><b>Gera um identificador único para uma aula utilizando um formato pré-definido.</b></p>
     *
     * <p>O identificador é gerado no formato <code>"L###"</code>, onde <code>###</code> é um número incremental.</p>
     *
     * <p>O método utiliza um contador interno para garantir a unicidade dos IDs gerados. O contador
     * é incrementado automaticamente a cada chamada do método.</p>
     *
     * <p><b>Retorna:</b></p>
     * <ul>
     *   <li>Uma string que representa o ID único da aula no formato <code>"L###"</code>.</li>
     * </ul>
     */
    // Mét0do para gerar um ID de aula
    public static String gerarIdAula() {
        contadorID++; // Incrementa o contador a cada nova instância
        return String.format("L%03d", contadorID);
    }

    /**
     * <p><b>Obtém o identificador exclusivo da aula.</b></p>
     *
     * <p><b>Retorna:</b></p>
     * <ul>
     *   <li>Uma string que representa o ID único da aula.</li>
     * </ul>
     */
    // Getter para ID de aula
    public String getIDAula() {
        return idAula;
    }

    /**
     * <p><b>Retorna uma cópia da lista de alunos inscritos na aula.</b></p>
     *
     * <p>Este mét0do protege a lista original ao retornar uma nova instância.</p>
     *
     * <p><b>Retorna:</b></p>
     * <ul>
     *   <li>Uma lista contendo os alunos inscritos.</li>
     * </ul>
     */
    // Mét0do seguro para acesso à lista de alunos inscritos (apenas por Recepcionista e Professor)
    public List<Aluno> getInscricoes() {
//        Utilizador utilizador = Ginasio.getInstance().getUtilizadorActual();
//        if (utilizador instanceof Recepcionista || utilizador instanceof Professor) {
//            return new ArrayList<>(alunosInscritos); // Retorna uma cópia para proteger a lista original
//        }
//        return new ArrayList<>();
        return new ArrayList<>(alunosInscritos); // Retorna uma cópia para proteger a lista original
    }

    /**
     * <p><b>Inscreve um aluno numa aula, garantindo que os limites de participantes
     * não sejam excedidos e que o aluno ainda não esteja inscrito.</b></p>
     *
     * <p>Este mét0do verifica se o número de alunos inscritos é inferior ao limite
     * permitido e se o aluno fornecido ainda não está na lista de inscritos.
     * Caso ambas as condições sejam satisfeitas, o aluno será adicionado à lista
     * de inscritos e a operação de inscrição será bem-sucedida. Caso contrário,
     * a inscrição falhará.</p>
     *
     * <p><b>Parâmetros:</b></p>
     * <ul>
     *   <li><code>aluno</code>: O objeto <code>Aluno</code> que será inscrito na aula.</li>
     * </ul>
     *
     * <p><b>Retorna:</b></p>
     * <ul>
     *   <li><code>true</code> se a inscrição for bem-sucedida.</li>
     *   <li><code>false</code> caso contrário.</li>
     * </ul>
     */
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

    /**
     * <p><b>Remove um aluno da lista de alunos inscritos na aula.</b></p>
     *
     * <p><b>Parâmetros:</b></p>
     * <ul>
     *   <li><code>aluno</code>: O objeto <code>Aluno</code> que será removido da lista de inscritos.</li>
     * </ul>
     */
    // Mét0do para remover aluno da lista de inscritos
    public void removerAluno(Aluno aluno) {
        alunosInscritos.remove(aluno);
    }

    /**
     * <p><b>Retorna os detalhes de uma aula formatados numa única string.</b></p>
     *
     * <p>A string contém informações como:</p>
     * <ul>
     *   <li>ID da aula</li>
     *   <li>Tipo</li>
     *   <li>Dia</li>
     *   <li>Horário</li>
     *   <li>Vagas disponíveis</li>
     *   <li>Professor</li>
     *   <li>Descrição</li>
     *   <li>Intensidade</li>
     * </ul>
     *
     * <p><b>Retorna:</b></p>
     * <ul>
     *   <li>Uma string contendo todos os detalhes formatados da aula.</li>
     * </ul>
     */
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

    /**
     * <p><b>Regista a presença de um aluno específico numa aula.</b></p>
     *
     * <p>O mét0do verifica se o aluno está inscrito na aula e regista a sua presença
     * ou ausência no mapa de presenças.</p>
     *
     * <p><b>Parâmetros:</b></p>
     * <ul>
     *   <li><code>aluno</code>: O objeto <code>Aluno</code> cuja presença será registada.</li>
     *   <li><code>presente</code>: Um valor booleano indicando se o aluno está presente (<code>true</code>) ou ausente (<code>false</code>).</li>
     * </ul>
     */
    // Mét0do que regista a presença de um aluno específico numa aula
    public void assinalarPresenca(Aluno aluno, boolean presente) {
        if (alunosInscritos.contains(aluno)) {
            presencas.put(aluno, presente);
            System.out.println("Presença de " + aluno.getNome() + " registrada com sucesso.");
        } else {
            System.out.println("Erro: " + aluno.getNome() + " não está inscrito nesta aula.");
        }
    }

    /**
     * <p><b>Obtém o número de presenças registadas para uma aula.</b></p>
     *
     * <p>O mét0do conta o número de valores marcados como <code>true</code> no mapa de presenças.</p>
     *
     * <p><b>Retorna:</b></p>
     * <ul>
     *   <li>O número de presenças (ou seja, o número de alunos marcados como presentes).</li>
     * </ul>
     */
    // Mét0do que conta o número de presenças
    public int getNumeroPresencas() {
        return (int) presencas.values().stream().filter(presente -> presente).count();
    }

    /**
     * <p><b>Converte os dados da aula numa representação <code>JSONObject</code>.</b></p>
     *
     * <p><b>Retorna:</b></p>
     * <ul>
     *   <li>Um objeto <code>JSONObject</code> que contém detalhes sobre a aula, incluindo:</li>
     *   <ul>
     *     <li>ID da aula</li>
     *     <li>Horário</li>
     *     <li>Tipo</li>
     *     <li>Professor</li>
     *     <li>Capacidade</li>
     *     <li>Alunos inscritos</li>
     *     <li>Registos de presença</li>
     *   </ul>
     * </ul>
     */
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

        // Adicionar presenças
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


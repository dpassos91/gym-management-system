package Os.Maiores;

import lombok.Getter;
import lombok.Setter;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class Aula {
    private static int contadorID = 0; // Contador estático para gerar IDs únicos automaticamente
    private String idAula; // ID único para cada aula
    // Getter para horário
    @Getter
    @Setter
    public Horario horario;
    // Getter para professor
    @Getter
    @Setter
    public Professor professor;
    // Getter para tipo de aula
    @Getter
    @Setter
    public TipoAula tipoAula;
    // Setter para limite de participantes
    // A REVER SE PRECISAMOS DISTO AQUI
    // Getter para limite de participantes
    @Setter
    @Getter
    private int limiteParticipantes;
    @Getter
    private final ArrayList<Aluno> alunosInscritos = new ArrayList<>();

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
                System.out.println("Inscrição efectuada com sucesso!");
                return true; // Inscrição bem-sucedida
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

    @Override
    public String toString() {
        return "Aula{" +
                "idAula='" + idAula + '\'' +
                ", horario=" + horario +
                ", professor=" + professor +
                ", tipoAula=" + tipoAula +
                ", limiteParticipantes=" + limiteParticipantes +
                ", alunosInscritos=" + alunosInscritos +
                '}';
    }
}


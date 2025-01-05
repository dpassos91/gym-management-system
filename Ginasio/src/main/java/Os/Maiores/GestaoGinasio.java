package Os.Maiores;

import lombok.Getter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.*;

public class GestaoGinasio {
    //TODO
    // corrigir nomes pra PT e usar ficheiros de properties

    static final Logger logger =
            LogManager.getLogger("LoggerGinasio");

    static final ConfigReader configReader = new ConfigReader();

    private String username;
    private String password;
    @Getter
    protected HashMap<String, Utilizador> utilizadores;
    @Getter
    private ArrayList<Aula> aulas;
    @Getter
    private ArrayList<Subscricao> subs;
    @Getter
    private ArrayList<Horario> horarios;
    @Getter
    private ArrayList<TipoAula> tipoAulas;

    @Getter
    private Utilizador utilizadorActual = null;

    @Getter
    private final Scanner scanner = new Scanner(System.in);

    public GestaoGinasio() {
        this.utilizadores = new HashMap<>();
        this.aulas = new ArrayList<>();
        this.subs = new ArrayList<>();
        this.horarios = new ArrayList<>();
        this.tipoAulas = new ArrayList<>();
        configReader.initProp();
    }

    public void adicionarUtilizador(Utilizador utilizador) {
        utilizadores.put(utilizador.getUsername(), utilizador);
    }

    //TODO
    // Verificar privacidade dos métodos de inicialização de cenas abaixo

    void inicializarUtilizadores() {
        lerAlunos();
        lerProfessores();
        lerRecepcionistas();
    }

    private void lerAlunos() {
        String STUDENTS_FILE_PATH = configReader.getProperty("caminhoAlunos");
        File ficheiro = new LeitorFicheiros().readFile(STUDENTS_FILE_PATH);

        JSONArray jsonArray;

        try {
            // Lê t0do o conteúdo do arquivo como uma String
            String jsonString = Files.readString(ficheiro.toPath());
            // Converte a String para JSONArray
            jsonArray = new JSONArray(jsonString);
        } catch (IOException e) {
            logger.error("Erro ao ler o arquivo: {}", e.getMessage());
            throw new RuntimeException(e);
        }

        logger.info("Tamanho do Json array: {}", jsonArray.length());
        if (!jsonArray.isEmpty()) {
            jsonArray.forEach(jsonObject -> {
                if (jsonObject instanceof JSONObject alunoJsonObject) {
                    Subscricao subscricao = new Subscricao(alunoJsonObject.getJSONObject("subscricao"));
                    Utilizador utilizador = new Aluno(alunoJsonObject, subscricao);
                    adicionarUtilizador(utilizador);
                }
            });
        }
    }

    private void lerProfessores() {
        String PROFESSORES_FILE_PATH = configReader.getProperty("caminhoProfessores");
        File ficheiro = new LeitorFicheiros().readFile(PROFESSORES_FILE_PATH);

        JSONArray jsonArray;

        try {
            // Lê t0do o conteúdo do arquivo como uma String
            String jsonString = Files.readString(ficheiro.toPath());
            // Converte a String para JSONArray
            jsonArray = new JSONArray(jsonString);
        } catch (IOException e) {
            logger.error("Erro ao ler o arquivo: {}", e.getMessage());
            throw new RuntimeException(e);
        }

        logger.info("Tamanho do Json array: {}", jsonArray.length());
        if (!jsonArray.isEmpty()) {
            jsonArray.forEach(jsonObject -> {
                if (jsonObject instanceof JSONObject professorJsonObject) {
                    Utilizador utilizador = new Professor(professorJsonObject);
                    adicionarUtilizador(utilizador);
                }
            });
        }
    }

    private void lerRecepcionistas() {
        String RECEPCIONISTAS_FILE_PATH = configReader.getProperty("caminhoRecepcionistas");
        File ficheiro = new LeitorFicheiros().readFile(RECEPCIONISTAS_FILE_PATH);

        JSONArray jsonArray;

        try {
            // Lê t0do o conteúdo do arquivo como uma String
            String jsonString = Files.readString(ficheiro.toPath());
            // Converte a String para JSONArray
            jsonArray = new JSONArray(jsonString);
        } catch (IOException e) {
            logger.error("Erro ao ler o arquivo: {}", e.getMessage());
            throw new RuntimeException(e);
        }

        logger.info("Tamanho do Json array: {}", jsonArray.length());
        if (!jsonArray.isEmpty()) {
            jsonArray.forEach(jsonObject -> {
                if (jsonObject instanceof JSONObject recepcionistaJsonObject) {
                    Utilizador utilizador = new Recepcionista(recepcionistaJsonObject);
                    adicionarUtilizador(utilizador);
                }
            });
        }
    }

    private void lerAulas() {
        String AULAS_FILE_PATH = configReader.getProperty("caminhoAulas");
        File ficheiro = new LeitorFicheiros().readFile(AULAS_FILE_PATH);

        JSONArray jsonArray;

        try {
            // Lê t0do o conteúdo do arquivo como uma String
            String jsonString = Files.readString(ficheiro.toPath());
            // Converte a String para JSONArray
            jsonArray = new JSONArray(jsonString);
        } catch (IOException e) {
            logger.error("Erro ao ler o arquivo: {}", e.getMessage());
            throw new RuntimeException(e);
        }

        logger.info("Tamanho do Json array: {}", jsonArray.length());
        if (!jsonArray.isEmpty()) {
            GestaoGinasio ginasio = Ginasio.getInstance();
            final int[] i = {0};

            jsonArray.forEach(jsonObject -> {
                if (jsonObject instanceof JSONObject aulasJsonObject) {

                    Aula aula = new Aula(aulasJsonObject);

                    aulas.add(aula);
                }
            });
        }

        for (Utilizador utilizador : Ginasio.getInstance().getUtilizadores().values()) {
            if (utilizador instanceof Aluno aluno) {
                for (Aula aula : aulas) {
                    if (aula.getAlunosInscritos().stream().anyMatch(student -> student.getId().equals(aluno.getId()))) {
                        aluno.getAulas().add(aula);
                    }
                }
            }
        }
    }

    void inicializarAulas() {
        lerAulas();

        Random random = new Random();

        List<Professor> professorList = new ArrayList<>();
        List<Integer> posicoesUsadas = new ArrayList<>();

        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Professor) {
                professorList.add((Professor) utilizador);
            }
        }

        if (professorList.isEmpty()) {
            logger.error("Não houve nenhum professor encontrado.");
            throw new RuntimeException();
        }

        int randomInt = random.nextInt(professorList.size());
        posicoesUsadas.add(randomInt);

        //aulas.add(new Aula(horario, aulaYoga, professorList.get(randomInt), 10));

        TipoAula aulaPilates = new TipoAula("Pilates", "Pilates para iniciantes", "Acessível");

        do {
            randomInt = random.nextInt(professorList.size());
        } while (posicoesUsadas.contains(randomInt));
        //aulas.add(new Aula(horario, aulaPilates, professorList.get(randomInt), 18));
    }

    void inicializarSubscricoes() {
        subs.add(new SubLivreTransito());
        subs.add(new SubOffPeak());
        subs.add(new SubRegular());
    }

    public void exibirLogin() {
        VerificadorInputs verificadorInputs = new VerificadorInputs();
        System.out.println("Bem-vindo ao Ginásio");
        System.out.print("Credenciais existentes:" + utilizadores + "\n");
        System.out.println("Introduza as suas credenciais");

        System.out.print("Username: ");
        username = verificadorInputs.verificaInputString();

        System.out.print("Password: ");
        password = verificadorInputs.verificaInputString();

        // TODO REFAZER O MENU

        Utilizador utilizador = utilizadores.get(username);
        if (utilizador != null && utilizador.getPassword().equals(password)) {
            System.out.println("Login efetuado com sucesso, a redirecionar:");
            utilizadorActual = utilizador;

            if (utilizadorActual instanceof Recepcionista) {
                clearScreen();
                logger.info("Login de Recepcionista efetuado --> User: " + utilizador.getUsername());
                Recepcionista recepcionistaActual = (Recepcionista) utilizadorActual;
                recepcionistaActual.menuRecepcionista();
                //((Recepcionista) utilizadorActual).menuRecepcionista();
            }
            if (utilizadorActual instanceof Professor) {
                clearScreen();
                logger.info("Login de Professor efetuado --> User: " + utilizador.getUsername());
                Professor professorActual = (Professor) utilizadorActual;
                professorActual.menuProfessor();
            }
            if (utilizadorActual instanceof Aluno) {
                clearScreen();
                logger.info("Login de Aluno efetuado --> User: " + utilizador.getUsername());
                Aluno alunoActual = (Aluno) utilizadorActual;
                alunoActual.menuAluno();
                //((Aluno) utilizadorActual).menuAluno();
            }
        } else {
            logger.error("Credenciais inválidas --> User: " + username);
            System.out.print("Credenciais inválidas. Deseja tentar novamente? (sim/não): ");
            String resposta = verificadorInputs.verificaInputString().toLowerCase();

            while (!resposta.equals("não") && !resposta.equals("sim")) {
                System.out.print("Resposta inválida. Por favor, responda com 'sim' ou 'não': ");
                resposta = verificadorInputs.verificaInputString().toLowerCase();
            }
            if (resposta.equals("sim")) {
                clearScreen();
                exibirLogin();
            }

            if (resposta.equals("não")) {
                GestaoGinasio.clearScreen();
                logger.info("Sessão encerrada sem autenticação.");
                System.out.println("Obrigado por utilizar os nossos serviços :)");
                logout();
            }
        }
    }

    public void logout() {
        if (utilizadorActual != null) {
            System.out.println("Logout efetuado com sucesso. Até breve, " + utilizadorActual.getNome() + "!");
            logger.info("Programa a terminar, utilizador %s a fazer logout.".formatted(utilizadorActual.getId()));
            scanner.close();
            System.exit(0);
//            logger.info("Logout: --> User: " + username);
//            utilizadorActual = null;
        }
    }

    public static void clearScreen() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    public Utilizador encontrarUtilizadorPorID(String ID) {
        for (Utilizador u : utilizadores.values()) {
            if (u.getId().equals(ID)) {
                return u;
            }
        }
        return null; // Retorna null se nenhum usuário com esse ID foi encontrado
    }

    public void atualizarTudo() {
        atualizarAlunos();
        atualizarAulas();
        atualizarProfessores();
        atualizarRecepcionistas();
    }

    public void atualizarAlunos() {
        JSONArray jsonArray = new JSONArray();

        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Aluno aluno) {
                logger.info("A converter %s".formatted(aluno.getNome()));
                JSONObject jsonObject = aluno.toJSONObject();
                jsonArray.put(jsonObject);
            }
        }
        String jsonString = null;
        try {
            jsonString = jsonArray.toString();
        } catch (Exception e) {
            logger.error("Erro ao serializar a lista de alunos para gravar.");
        }
        if(jsonString == null){
            logger.error("Erro ao converter a String.");
         System.exit(1);
        }

        GravaFicheiros.gravarAlteracoes("Alunos", jsonArray);
    }

    public void atualizarProfessores() {
        JSONArray jsonArray = new JSONArray();
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Professor) {
                jsonArray.put(((Professor) utilizador).toJSONObject());
            }
        }
        GravaFicheiros.gravarAlteracoes("Professores", jsonArray);
    }

    public void atualizarRecepcionistas() {
        JSONArray jsonArray = new JSONArray();
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Recepcionista) {
                jsonArray.put(((Recepcionista) utilizador).toJSONObject());
            }
        }
        GravaFicheiros.gravarAlteracoes("Recepcionistas", jsonArray);
    }

    public void atualizarAulas() {
        JSONArray jsonArray = new JSONArray();
        for (Aula aula : aulas) {
            jsonArray.put(aula.toJSONObject());
        }
        GravaFicheiros.gravarAlteracoes("Aulas", jsonArray);
    }
}
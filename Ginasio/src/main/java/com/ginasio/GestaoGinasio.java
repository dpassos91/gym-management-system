package com.ginasio;

import lombok.Getter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileWriter;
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

        logger.info("A criar " + jsonArray.length() + " alunos...");
        if (!jsonArray.isEmpty()) {
            jsonArray.forEach(jsonObject -> {
                if (jsonObject instanceof JSONObject alunoJsonObject) {
                    Subscricao subscricao = new Subscricao(alunoJsonObject.getJSONObject("subscricao"));
                    Utilizador utilizador = new Aluno(alunoJsonObject, subscricao);
                    try {
                        //utilizador.setPassword(Encriptacao.encriptaPassword(utilizador.getPassword()));
                    } catch (Exception e) {
                        logger.error("Erro ao desencriptar a password");
                        throw new RuntimeException(e);
                    }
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

        logger.info("A criar " + jsonArray.length() + " professores...");
        if (!jsonArray.isEmpty()) {
            jsonArray.forEach(jsonObject -> {
                if (jsonObject instanceof JSONObject professorJsonObject) {
                    Utilizador utilizador = new Professor(professorJsonObject);
                    try {
                        // utilizador.setPassword(Encriptacao.encriptaPassword(utilizador.getPassword()));
                        //utilizador.setPassword(Encriptacao.desencriptaPassword(utilizador.getPassword()));
                    } catch (Exception e) {
                        logger.error("Erro ao desencriptar a password");
                        throw new RuntimeException(e);
                    }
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

        logger.info("A criar " + jsonArray.length() + " Recepcionistas...");
        if (!jsonArray.isEmpty()) {
            jsonArray.forEach(jsonObject -> {
                if (jsonObject instanceof JSONObject recepcionistaJsonObject) {
                    Utilizador utilizador = new Recepcionista(recepcionistaJsonObject);
                    try {
                        // utilizador.setPassword(Encriptacao.encriptaPassword(utilizador.getPassword()));
                        //utilizador.setPassword(Encriptacao.desencriptaPassword(utilizador.getPassword()));
                    } catch (Exception e) {
                        logger.error("Erro ao desencriptar a password");
                        throw new RuntimeException(e);
                    }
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

        logger.info("A criar " + jsonArray.length() + " aulas...");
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
        String passwordDesencriptada = "";
        try {
            passwordDesencriptada = Encriptacao.desencriptaPassword(utilizador.getPassword());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        if (passwordDesencriptada.equals(password)) {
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
            atualizarTudo();
            scanner.close();
            System.exit(0);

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
        atualizarAulas();
        atualizarAlunos();
        atualizarProfessores();
        atualizarRecepcionistas();
        //gravaSalvaguardaTxt();
    }

    private void gravaSalvaguardaTxt() {
        JSONArray jsonArray = new JSONArray();

        for (Utilizador utilizador : utilizadores.values()) {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("username", utilizador.getUsername());
            try {
                jsonObject.put("password", Encriptacao.desencriptaPassword(utilizador.getPassword()));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            jsonArray.put(jsonObject);
        }

        String filePath = "files//lista desencriptada.txt";

        try (FileWriter fileWriter = new FileWriter(filePath)) {
            fileWriter.write(jsonArray.toString(4));
        } catch (IOException e) {
            throw new RuntimeException("Erro ao gravar alterações: " + e.getMessage());
        }
    }

    public void atualizarAlunos() {
        JSONArray jsonArray = new JSONArray();

        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Aluno aluno) {
                JSONObject jsonObject = aluno.toJSONObject();
                try {
                    //jsonObject.put("password", Encriptacao.encriptaPassword(jsonObject.getString("password")));
                } catch (Exception e) {
                    logger.error("Erro ao encriptar a password.");
                    throw new RuntimeException(e);
                }
                jsonArray.put(jsonObject);
            }
        }
        String jsonString = null;
        try {
            jsonString = jsonArray.toString();
        } catch (Exception e) {
            logger.error("Erro ao serializar a lista de alunos para gravar.");
        }
        if (jsonString == null) {
            logger.error("Erro ao converter a String.");
            System.exit(1);
        }

        GravaFicheiros.gravarAlteracoes("Alunos", jsonArray);
    }

    public void atualizarProfessores() {
        JSONArray jsonArray = new JSONArray();
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Professor professor) {
                JSONObject jsonObject = professor.toJSONObject();
                try {
                    //jsonObject.put("password", Encriptacao.encriptaPassword(jsonObject.getString("password")));
                } catch (Exception e) {
                    logger.error("Erro ao encriptar a password.");
                    throw new RuntimeException(e);
                }
                jsonArray.put(jsonObject);
            }
        }
        GravaFicheiros.gravarAlteracoes("Professores", jsonArray);
    }

    public void atualizarRecepcionistas() {
        JSONArray jsonArray = new JSONArray();
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Recepcionista recepcionista) {
                JSONObject jsonObject = recepcionista.toJSONObject();
                try {
                    //jsonObject.put("password", Encriptacao.encriptaPassword(jsonObject.getString("password")));
                } catch (Exception e) {
                    logger.error("Erro ao encriptar a password.");
                    throw new RuntimeException(e);
                }
                jsonArray.put(jsonObject);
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
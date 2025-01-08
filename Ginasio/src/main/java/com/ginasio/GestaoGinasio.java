package com.ginasio;

//TODO
// Quando nos enganamos nas credenciais/quando não encontra utilizador programa crasha (login)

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

    static final Logger logger = LogManager.getLogger("LoggerGinasio");

    static final ConfigLeitor configReader = new ConfigLeitor();

    private String username;
    private String password;
    // Getter para hashmap de utilizadores
    @Getter
    protected HashMap<String, Utilizador> utilizadores;
    // Getter para aulas
    @Getter
    private ArrayList<Aula> aulas;
    // Getter para subscrições
    @Getter
    private ArrayList<Subscricao> subs;
    // Getter para horários
    @Getter
    private ArrayList<Horario> horarios;
    // Getter para tipos de aula
    @Getter
    private ArrayList<TipoAula> tipoAulas;
    // Getter para utilizadorActual
    @Getter
    private Utilizador utilizadorActual = null;
    // Getter para scanner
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

    // Mét0do que inicializa utilizadores no sistema
    void inicializarUtilizadores() {
        lerAlunos();
        lerProfessores();
        lerRecepcionistas();
    }

    // Mét0do para carregar e criar objectos Aluno a partir de um arquivo JSON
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
                    adicionarUtilizador(utilizador);
                }
            });
        }

    }

    // Mét0do para carregar e criar objectos Professor a partir de um arquivo JSON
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
                    adicionarUtilizador(utilizador);
                }
            });
        }
    }

    // Mét0do para carregar e criar objectos Recepcionista partir de um arquivo JSON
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
                    adicionarUtilizador(utilizador);
                }
            });
        }
    }

    // Mét0do para carregar e criar objectos Aula a partir de um arquivo JSON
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

    // Mét0do que inicializa aulas no sistema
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

    // Mét0do que incializa subsrições no sistema
    void inicializarSubscricoes() {
        subs.add(new SubLivreTransito());
        subs.add(new SubOffPeak());
        subs.add(new SubRegular());
    }

    // Mét0do para login no sistema
    public void exibirLogin() {
        VerificadorInputs verificadorInputs = new VerificadorInputs();

        while (true) {
        System.out.println("Bem-vindo ao Ginásio");
        System.out.print("Credenciais existentes:" + utilizadores + "\n");
        System.out.println("Introduza as suas credenciais");


            System.out.print("Username: ");
            username = verificadorInputs.verificaInputString();

            System.out.print("Password: ");
            password = verificadorInputs.verificaInputString();

            Utilizador utilizador = utilizadores.get(username);

            if (utilizador == null) {
                logger.error("Username não encontrado --> User: " + username);
                System.out.println();
                System.out.println("Username não encontrado.");
            } else {
                String passwordDesencriptada;
                try {
                    passwordDesencriptada = Encriptacao.desencriptaPassword(utilizador.getPassword());
                } catch (Exception e) {
                    logger.error("Erro ao desencriptar a senha", e);
                    System.out.println("Ocorreu um erro. Por favor, tente novamente.");
                    continue;
                }

                if (passwordDesencriptada.equals(password)) {
                    System.out.println("Login efetuado com sucesso, a redirecionar:");
                    utilizadorActual = utilizador;

                    if (utilizadorActual instanceof Recepcionista recepcionista) {
                        clearScreen();
                        logger.info("Login de Recepcionista efetuado --> User: " + utilizador.getUsername());
                        recepcionista.menuRecepcionista();
                    } else if (utilizadorActual instanceof Professor professor) {
                        clearScreen();
                        logger.info("Login de Professor efetuado --> User: " + utilizador.getUsername());
                        professor.menuProfessor();
                    } else if (utilizadorActual instanceof Aluno aluno) {
                        clearScreen();
                        logger.info("Login de Aluno efetuado --> User: " + utilizador.getUsername());
                        aluno.menuAluno();
                    }
                    return;
                } else {
                    logger.error("Senha incorreta --> User: " + username);
                    System.out.println();
                    System.out.println("Password incorreta.");
                }
            }

            System.out.println();
            System.out.println("Deseja tentar novamente?");
            System.out.println("1. Sim");
            System.out.println("2. Não");
            System.out.println();
            System.out.print("Escolha uma opção: ");

            //TODO
            // Ver metodo leOpcao (mudança para static)

            int escolha = Utilizador.leOpcao(2);

            if (escolha == 2) {
                GestaoGinasio.clearScreen();
                logger.info("Sessão encerrada sem autenticação.");
                System.out.println("Obrigado por utilizar os nossos serviços :)");
                logout();
                return;
            }
            clearScreen();
        }
    }

    /*public void exibirLogin() {
        VerificadorInputs verificadorInputs = new VerificadorInputs();
        System.out.println("Bem-vindo ao Ginásio");
        System.out.print("Credenciais existentes:" + utilizadores + "\n");
        System.out.println("Introduza as suas credenciais");

        System.out.print("Username: ");
        username = verificadorInputs.verificaInputString();

        System.out.print("Password: ");
        password = verificadorInputs.verificaInputString();

        Utilizador utilizador = utilizadores.get(username);
        String passwordDesencriptada;
        try {
            passwordDesencriptada = Encriptacao.desencriptaPassword(utilizador.getPassword());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        if (passwordDesencriptada.equals(password)) {
            System.out.println("Login efetuado com sucesso, a redirecionar:");
            utilizadorActual = utilizador;

            if (utilizadorActual instanceof Recepcionista recepcionista) {
                clearScreen();
                logger.info("Login de Recepcionista efetuado --> User: " + utilizador.getUsername());
                recepcionista.menuRecepcionista();
            }
            if (utilizadorActual instanceof Professor professor) {
                clearScreen();
                logger.info("Login de Professor efetuado --> User: " + utilizador.getUsername());
                professor.menuProfessor();
            }
            if (utilizadorActual instanceof Aluno aluno) {
                clearScreen();
                logger.info("Login de Aluno efetuado --> User: " + utilizador.getUsername());
                aluno.menuAluno();
            }
        } else {
            logger.error("Credenciais inválidas --> User: " + username);
            System.out.println();
            System.out.println("Credenciais inválidas. Deseja tentar novamente?");
            System.out.println("1. Sim");
            System.out.println("2. Não");
            System.out.println();
            System.out.print("Escolha uma opção: ");

            //TODO
            // Perguntar ao Nuno se é boa prática chamar aqui o utilizador

            int escolha = utilizador.leOpcao(2);

            switch (escolha) {
                case 1:
                    clearScreen();
                    exibirLogin();
                    break;
                case 2:
                    GestaoGinasio.clearScreen();
                    logger.info("Sessão encerrada sem autenticação.");
                    System.out.println("Obrigado por utilizar os nossos serviços :)");
                    logout();
                    break;
            }
        }
    }*/

    // Mét0do para logout do sistema
    public void logout() {
        if (utilizadorActual != null) {
            System.out.println("Logout efetuado com sucesso. Até breve, " + utilizadorActual.getNome() + "!");
            logger.info("Programa a terminar, utilizador %s a fazer logout.".formatted(utilizadorActual.getId()));
            atualizarTudo();
            scanner.close();
            System.exit(0);

        }
    }

    // Mét0do para limpar visor
    public static void clearScreen() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    // Mét0do para encontrar utilizar por ID
    public Utilizador encontrarUtilizadorPorID(String ID) {
        for (Utilizador u : utilizadores.values()) {
            if (u.getId().equals(ID)) {
                return u;
            }
        }
        return null; // Retorna null se nenhum usuário com esse ID foi encontrado
    }

    // Mét0do para actualização geral de ficheiros
    public void atualizarTudo() {
        atualizarAulas(); // TODO remover comentário depois de as aulas estarem a gravar bem
        atualizarAlunos();
        atualizarProfessores();
        atualizarRecepcionistas();
        //gravaSalvaguardaTxt();
    }

    // Mét0do que grava uma lista de utilizadores desencriptada em formato JSON num ficheiro de texto como backup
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

    // Mét0do para actualizar o ficheiro de alunos
    public void atualizarAlunos() {
        JSONArray jsonArray = new JSONArray();

        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Aluno aluno) {
                JSONObject jsonObject = aluno.toJSONObject();
//                try {
//                    jsonObject.put("password", Encriptacao.encriptaPassword(jsonObject.getString("password")));
//                } catch (Exception e) {
//                    throw new RuntimeException(e);
//                }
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

    // Mét0do para actualizar o ficheiro de professores
    public void atualizarProfessores() {
        JSONArray jsonArray = new JSONArray();
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Professor professor) {
                JSONObject jsonObject = professor.toJSONObject();
//                try {
//                    jsonObject.put("password", Encriptacao.encriptaPassword(jsonObject.getString("password")));
//                } catch (Exception e) {
//                    throw new RuntimeException(e);
//                }
                jsonArray.put(jsonObject);
            }
        }
        GravaFicheiros.gravarAlteracoes("Professores", jsonArray);
    }

    // Mét0do para actualizar o ficheiro de recepcionistas
    public void atualizarRecepcionistas() {
        JSONArray jsonArray = new JSONArray();
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Recepcionista recepcionista) {
                JSONObject jsonObject = recepcionista.toJSONObject();
//                try {
//                    jsonObject.put("password", Encriptacao.encriptaPassword(jsonObject.getString("password")));
//                } catch (Exception e) {
//                    throw new RuntimeException(e);
//                }
                jsonArray.put(jsonObject);
            }
        }
        GravaFicheiros.gravarAlteracoes("Recepcionistas", jsonArray);
    }

    // Mét0do para actualizar o ficheiro de aulas
    public void atualizarAulas() {
        JSONArray jsonArray = new JSONArray();
        for (Aula aula : aulas) {
            jsonArray.put(aula.toJSONObject());
        }
        GravaFicheiros.gravarAlteracoes("Aulas", jsonArray);
    }
}
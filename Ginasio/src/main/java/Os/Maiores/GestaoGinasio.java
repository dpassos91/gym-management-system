package Os.Maiores;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

public class GestaoGinasio {
    //TODO
    // corrigir nomes pra PT e usar ficheiros de properties

    private final String STUDENTS_FILE_PATH = "students.json";
    static final Logger logger =
            LogManager.getLogger("LoggerGinasio");

    private String username;
    private String password;
    //private Scanner sc; // Dependência injetada
    Scanner sc = new Scanner(System.in);
    protected HashMap<String, Utilizador> utilizadores;
    public ArrayList<Aula> aulas;
    public ArrayList<Subscricao> subs;
    public ArrayList<Horario> horarios;
    public ArrayList<TipoAula> tipoAulas;
    Utilizador utilizadorActual = null;

    public GestaoGinasio() {
        this.utilizadores = new HashMap<>();
        this.aulas = new ArrayList<>();
        this.subs = new ArrayList<>();
        this.horarios = new ArrayList<>();
        this.tipoAulas = new ArrayList<>();
        inicializarSubscricoes();
        inicializarUtilizadores();
        inicializarAulas();
    }

    public Utilizador getUtilizadorActual() {
        return utilizadorActual;
    }

    public void adicionarUtilizador(Utilizador utilizador) {
        utilizadores.put(utilizador.getUsername(), utilizador);
    }

    //TODO
    // Verificar privacidade dos métodos de inicialização de cenas abaixo

    private void inicializarUtilizadores() {
        lerAlunos();

        adicionarUtilizador(new Recepcionista("baratheon", "123", "recep", "Diogo", "09876", this, sc));
        adicionarUtilizador(new Professor("anocas", "456", "prof", "Ana", "12345", this, sc));
//        adicionarUtilizador(new Aluno("camilo", "789", "aluno", "Camilo", "23456", subs.get(0), sc));
        adicionarUtilizador(new Recepcionista("sousa", "432", "recep", "Sofia", "11111", this, sc));
        adicionarUtilizador(new Professor("matos", "321", "prof", "Miguel", "22222",this, sc));
//        adicionarUtilizador(new Aluno("freitas", "210", "aluno", "Felipe", "33333", subs.get(1), sc));
        adicionarUtilizador(new Recepcionista("dias", "654", "recep", "Diana", "44444", this, sc));
        adicionarUtilizador(new Professor("silva", "987", "prof", "Simão", "55555",this, sc));
//        adicionarUtilizador(new Aluno("melo", "876", "aluno", "Mariana", "66666", subs.get(0), sc));
        adicionarUtilizador(new Recepcionista("lima", "765", "recep", "Luís", "77777", this, sc));
        adicionarUtilizador(new Professor("costa", "654", "prof", "Clara", "88888",this, sc));
//        adicionarUtilizador(new Aluno("pinto", "543", "aluno", "Paulo", "99999", subs.get(1), sc));
        adicionarUtilizador(new Recepcionista("nunes", "321", "recep", "Nuno", "10101", this, sc));
        adicionarUtilizador(new Professor("rocha", "210", "prof", "Rita", "20202",this, sc));
//        adicionarUtilizador(new Aluno("correia", "109", "aluno", "Carlos", "30303", subs.get(0), sc));
        adicionarUtilizador(new Recepcionista("luz", "098", "recep", "Laura", "40404", this, sc));
        adicionarUtilizador(new Professor("mendes", "987", "prof", "Marco", "50505",this, sc));
//        adicionarUtilizador(new Aluno("lopes", "876", "aluno", "Lara", "60606", subs.get(1), sc));
        adicionarUtilizador(new Recepcionista("santos", "765", "recep", "Sérgio", "70707", this, sc));
        adicionarUtilizador(new Professor("ferreira", "654", "prof", "Fábio", "80808",this, sc));
//        adicionarUtilizador(new Aluno("oliveira", "543", "aluno", "Olivia", "90909", subs.get(0), sc));
        adicionarUtilizador(new Recepcionista("ribeiro", "432", "recep", "Ricardo", "11211", this, sc));
        adicionarUtilizador(new Professor("cardoso", "321", "prof", "Carla", "21312",this, sc));
    }

    private void lerAlunos() {
        File ficheiro = new LeitorFicheiros().readFile(STUDENTS_FILE_PATH);

        JSONArray jsonArray;

        try {
            // Lê todo o conteúdo do arquivo como uma String
            String jsonString = Files.readString(ficheiro.toPath());
            // Converte a String para JSONArray
            jsonArray = new JSONArray(jsonString);
        } catch (IOException e) {
            logger.error("Erro ao ler o arquivo: {}", e.getMessage());
            throw new RuntimeException(e);
        }

        System.out.println("Tamanho do Json array: "+jsonArray.length());
        if(!jsonArray.isEmpty()){
            jsonArray.forEach(jsonObject -> {
                if (jsonObject instanceof JSONObject alunoJsonObject) {
                    Subscricao subscricao = new Subscricao(alunoJsonObject.getJSONObject("subscricao"));
                    Utilizador utilizador = new Aluno(alunoJsonObject, subscricao, this, sc);
                    adicionarUtilizador(utilizador);
                }
            });
        }
    }

    private void inicializarAulas() {
        Horario horario = new Horario(DayOfWeek.MONDAY, LocalTime.of(17, 0), LocalTime.of(18, 0), LocalDate.of(2024, 1, 1),
                LocalDate.of(2025, 12, 31));
        TipoAula aulaYoga = new TipoAula("Yoga", "Yoga para iniciantes", "Acessível");
        aulas.add(new Aula(this, horario, aulaYoga, "P001", 10));

        TipoAula aulaPilates = new TipoAula("Pilates", "Pilates para iniciantes", "Acessível");
        aulas.add(new Aula(this, horario, aulaPilates, "P002", 18));
    }

    private void inicializarSubscricoes() {
        subs.add(new SubLivreTransito());
        subs.add(new SubRegular());
        subs.add(new SubOffPeak());
    }

    public void exibirLogin() {

        System.out.println("Bem-vindo ao Ginásio");
        System.out.print("Credenciais existentes:" + utilizadores + "\n");
        System.out.println("Introduza as suas credenciais");

        System.out.print("Username: ");
        username = sc.nextLine();

        System.out.print("Password: ");
        password = sc.nextLine();

        Utilizador utilizador = utilizadores.get(username);
        if (utilizador != null && utilizador.getPassword().equals(password)) {
            System.out.println("Login efetuado com sucesso, a redirecionar:");
            utilizadorActual = utilizador;

            if (utilizadorActual instanceof Recepcionista) {
                clearScreen();
                ((Recepcionista) utilizadorActual).menuRecepcionista();
                logger.info("Login de Recepcionista efetuado --> User: " + utilizador.getUsername());
            }
            if (utilizadorActual instanceof Professor) {
                clearScreen();
                ((Professor) utilizadorActual).menuProfessor(this);
                logger.info("Login de Professor efetuado --> User: " + utilizador.getUsername());
            }
            if (utilizadorActual instanceof Aluno) {
                clearScreen();
                ((Aluno) utilizadorActual).menuAluno(this);
                logger.info("Login de Aluno efetuado --> User: " + utilizador.getUsername());
            }
        } else {
            logger.error("Credenciais inválidas --> User: " + username);
            System.out.print("Credenciais inválidas. Deseja tentar novamente? (sim/não): ");
            String resposta = sc.nextLine().toLowerCase();

            while (!resposta.equals("não") && !resposta.equals("sim")) {
                System.out.print("Resposta inválida. Por favor, responda com 'sim' ou 'não': ");
                resposta = sc.nextLine().toLowerCase();
            }
            if (resposta.equals("sim")) {
                clearScreen();
                exibirLogin();
            }

            if (resposta.equals("não")) {
                GestaoGinasio.clearScreen();
                System.out.println("Obrigado por utilizar os nossos serviços :)");
                logger.info("Sessão encerrada sem autenticação.");
                logout();
            }
        }
    }

    public void logout() {
        if (utilizadorActual != null) {
            System.out.println("Logout efetuado com sucesso. Até breve, " + utilizadorActual.getNome() + "!");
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
            if (u.getID().equals(ID)) {
                return u;
            }
        }
        return null; // Retorna null se nenhum usuário com esse ID foi encontrado
    }

    public HashMap<String, Utilizador> getUtilizadores() {
        return utilizadores;
    }

    public ArrayList<Subscricao> getSubs() {
        return subs;
    }

    public ArrayList<Aula> getAulas() {
        return aulas;
    }

    public ArrayList<Horario> getHorarios() {
        return horarios;
    }

    public ArrayList<TipoAula> getTipoAulas() {
        return tipoAulas;
    }


}

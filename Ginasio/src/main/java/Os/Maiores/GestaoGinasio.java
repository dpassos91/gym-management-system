package Os.Maiores;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GestaoGinasio {

    static final Logger logger =
            LogManager.getLogger("LoggerGinasio");

    private String username;
    private String password;
    private Scanner sc; // Dependência injetada
    protected HashMap<String, Utilizador> utilizadores;
    public ArrayList<Aula> aulas;
    public ArrayList<Subscricao> subs;
    Utilizador utilizadorActual = null;

    public GestaoGinasio(Scanner sc) {
        this.sc = sc;
        this.utilizadores = new HashMap<>();
        this.aulas = new ArrayList<>();
        this.subs = new ArrayList<>();
        inicializarSubscricoes();
        inicializarUtilizadores();
        inicializarAulas();
    }

    public Utilizador getUtilizadorActual() {
        return utilizadorActual;
    }

    private void inicializarUtilizadores() {
        utilizadores.put("baratheon", new Recepcionista("baratheon", "123", "recep", "Diogo", "09876", this, sc));
        utilizadores.put("anocas", new Professor("anocas", "456", "prof", "Ana", "12345", sc));
        utilizadores.put("camilo", new Aluno("camilo", "789", "aluno", "Camilo", "23456", subs.getFirst(), sc));
        utilizadores.put("sousa", new Recepcionista("sousa", "432", "recep", "Sofia", "11111", this, sc));
        utilizadores.put("matos", new Professor("matos", "321", "prof", "Miguel", "22222", sc));
        utilizadores.put("freitas", new Aluno("freitas", "210", "aluno", "Felipe", "33333", subs.get(1), sc));
        utilizadores.put("dias", new Recepcionista("dias", "654", "recep", "Diana", "44444", this, sc));
        utilizadores.put("silva", new Professor("silva", "987", "prof", "Simão", "55555", sc));
        utilizadores.put("melo", new Aluno("melo", "876", "aluno", "Mariana", "66666", subs.getFirst(),sc));
        utilizadores.put("lima", new Recepcionista("lima", "765", "recep", "Luís", "77777", this, sc));
        utilizadores.put("costa", new Professor("costa", "654", "prof", "Clara", "88888", sc));
        utilizadores.put("pinto", new Aluno("pinto", "543", "aluno", "Paulo", "99999", subs.get(1), sc));
        utilizadores.put("nunes", new Recepcionista("nunes", "321", "recep", "Nuno", "10101", this, sc));
        utilizadores.put("rocha", new Professor("rocha", "210", "prof", "Rita", "20202", sc));
        utilizadores.put("correia", new Aluno("correia", "109", "aluno", "Carlos", "30303", subs.getFirst(), sc));
        utilizadores.put("luz", new Recepcionista("luz", "098", "recep", "Laura", "40404", this, sc));
        utilizadores.put("mendes", new Professor("mendes", "987", "prof", "Marco", "50505", sc));
        utilizadores.put("lopes", new Aluno("lopes", "876", "aluno", "Lara", "60606", subs.get(1), sc));
        utilizadores.put("santos", new Recepcionista("santos", "765", "recep", "Sérgio", "70707", this, sc));
        utilizadores.put("ferreira", new Professor("ferreira", "654", "prof", "Fábio", "80808", sc));
        utilizadores.put("oliveira", new Aluno("oliveira", "543", "aluno", "Olivia", "90909", subs.getFirst(), sc));
        utilizadores.put("ribeiro", new Recepcionista("ribeiro", "432", "recep", "Ricardo", "11211", this, sc));
        utilizadores.put("cardoso", new Professor("cardoso", "321", "prof", "Carla", "21312", sc));
    }

    public void inicializarAulas() {
        Horario horario = new Horario(DayOfWeek.MONDAY, LocalTime.of(17, 0), LocalTime.of(18,0),LocalDate.of(2024, 1, 1),
                LocalDate.of(2024, 2, 1));
        TipoAula tipoAula = new TipoAula("Yoga", "Yoga para iniciantes", "Acessível");
        aulas.add(new Aula(this, horario, tipoAula, "P001", 10));
    }

    public void inicializarSubscricoes () {
        subs.add(new SubLivreTransito());
        subs.add(new SubRegular());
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
            utilizadorActual = null;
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
}

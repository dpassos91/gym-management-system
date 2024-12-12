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
    Utilizador utilizadorActual = null;

    public GestaoGinasio(Scanner sc) {
        this.sc = sc;
        this.utilizadores = new HashMap<>();
        this.aulas = new ArrayList<>();
        inicializarUtilizadores();
        inicializarAulas();
    }

    public Utilizador getUtilizadorActual() {
        return utilizadorActual;
    }

    private void inicializarUtilizadores() {
        utilizadores.put("baratheon", new Recepcionista("baratheon", "123", "recep", "Diogo", "09876", sc));
        utilizadores.put("anocas", new Professor("anocas", "456", "prof", "Ana", "12345", sc));
        utilizadores.put("camilo", new Aluno("camilo", "789", "aluno", "Camilo", "23456", sc));
    }

    public void inicializarAulas() {
        Horario horario = new Horario(DayOfWeek.MONDAY, LocalTime.of(17, 0), LocalTime.of(18,0),LocalDate.of(2024, 1, 1),
                LocalDate.of(2024, 2, 1));
        TipoAula tipoAula = new TipoAula("Yoga", "Yoga para iniciantes", "Acessível");
        aulas.add(new Aula(this, horario, "P001", "));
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
                ((Recepcionista) utilizadorActual).menuRecepcionista(this);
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

}

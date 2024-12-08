package Os.Maiores;
import java.util.HashMap;
import java.util.Scanner;

public class GestaoGinasio {
    private String username;
    private String password;
    private Scanner sc; // Dependência injetada
    private HashMap<String, Utilizador> utilizadores;
    Utilizador utilizadorActual = null;

    public GestaoGinasio(Scanner sc) {
        this.sc = sc;
        this.utilizadores = new HashMap<>();
        inicializarUtilizadores();
    }

    public Utilizador getUtilizadorActual() {
        return utilizadorActual;
    }

    private void inicializarUtilizadores() {
        //utilizadores.put("Filipe", "12345");
        //utilizadores.put("Diogo", "12345");
        utilizadores.put("baratheon", new Recepcionista("baratheon", "123", "recep", "Diogo", "09876"));
        utilizadores.put("anocas", new Professor("anocas", "456", "prof", "Ana", "12345"));
        utilizadores.put("camilo", new Aluno("camilo", "789", "aluno", "Camilo", "23456"));
    }

    public void exibirLogin() {
        Scanner sc = new Scanner(System.in);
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
            } if (utilizadorActual instanceof Professor) {
                clearScreen();
                ((Professor) utilizadorActual).menuProfessor(this);
            } if (utilizadorActual instanceof Aluno) {
                clearScreen();
                ((Aluno) utilizadorActual).menuAluno(this);
            }
        } else {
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
                logout();
            }
        }
    }

    public void logout() {
        if (utilizadorActual != null) {
            System.out.println("Logout efetuado com sucesso. Até breve, " + utilizadorActual.getNome() + "!");
            utilizadorActual = null;
        }
    }

    public static void clearScreen() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
}

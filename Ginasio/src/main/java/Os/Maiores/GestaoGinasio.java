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

    private void inicializarUtilizadores() {
        //utilizadores.put("Filipe", "12345");
        //utilizadores.put("Diogo", "12345");
        utilizadores.put("baratheon", new Recepcionista("baratheon", "123", "recep", "Diogo", "09876"));
        utilizadores.put("anocas", new Professor("anocas", "456", "prof", "Ana", "12345"));
        utilizadores.put("camilo", new Aluno("camilo", "789", "aluno", "Camilo", "23456"));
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
            } if (utilizadorActual instanceof Professor) {
                clearScreen();
                ((Professor) utilizadorActual).menuProfessor();
            } if (utilizadorActual instanceof Aluno) {
                clearScreen();
                ((Aluno) utilizadorActual).menuAluno();
            }
        } else {
            System.out.println("Credenciais inválidas, tente novamente:");
        }

        //if(utilizadores.containsKey(username) && utilizadores.get(username).equals(password)) {
          //  System.out.println("Login efetuado com sucesso, a redirecionar:");
        //} else {
          //  System.out.println("Credenciais inválidas, tente novamente:");
        //}
    }

    public void logout() {
        if (utilizadorActual != null) {
            System.out.println("Logout efetuado com sucesso. Até breve, " + utilizadorActual.getNome() + "!");
            utilizadorActual = null;
        } else {
            System.out.println("Nenhum usuário está logado no momento.");
        }
    }

    public static void clearScreen() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
}

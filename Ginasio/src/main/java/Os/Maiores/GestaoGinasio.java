package Os.Maiores;
import java.util.HashMap;
import java.util.Scanner;

public class GestaoGinasio {
    private String username;
    private String password;
    private Scanner scanner; // Dependência injetada
    private HashMap<String, Utilizador> utilizadores;
    Utilizador utilizadorActual = null;

    public GestaoGinasio(Scanner scanner) {
        this.scanner = scanner;
        this.utilizadores = new HashMap<>();
        inicializarUtilizadores();
    }

    private void inicializarUtilizadores() {
        //utilizadores.put("Filipe", "12345");
        //utilizadores.put("Diogo", "12345");
        utilizadores.put("baratheon", new Recepcionista("baratheon", "123", "recep", "Diogo", "09876"));
    }

    public void exibirLogin() {
        System.out.println("Bem-vindo ao Ginásio");
        System.out.print("Credenciais existentes:" + utilizadores + "\n");
        System.out.println("Introduza as suas credenciais:");

        System.out.print("Username: ");
        username = scanner.nextLine();

        System.out.print("Password: ");
        password = scanner.nextLine();

        Utilizador utilizador = utilizadores.get(username);
        if (utilizador != null && utilizador.getPassword().equals(password)) {
            System.out.println("Login efetuado com sucesso, a redirecionar:");
            utilizadorActual = utilizador;
        } else {
            System.out.println("Credenciais inválidas, tente novamente:");
        }

        //if(utilizadores.containsKey(username) && utilizadores.get(username).equals(password)) {
          //  System.out.println("Login efetuado com sucesso, a redirecionar:");
        //} else {
          //  System.out.println("Credenciais inválidas, tente novamente:");
        //}
    }

    public static void clearScreen() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
}

package Os.Maiores;
import java.util.HashMap;
import java.util.Scanner;

public class GestaoGinasio {
    private String username;
    private String password;
    private Scanner scanner; // Dependência injetada
    private HashMap<String, String> utilizadores;

    public GestaoGinasio(Scanner scanner) {
        this.scanner = scanner;
        this.utilizadores = new HashMap<>();
        inicializarUtilizadores();
    }

    private void inicializarUtilizadores() {
        utilizadores.put("Filipe", "12345");
        utilizadores.put("Diogo", "12345");
    }

    public void exibirLogin() {
        System.out.println("Bem-vindo ao Ginásio");
        System.out.print("Credenciais existentes:" + utilizadores + "\n");
        System.out.println("Introduza as suas credenciais:");

        System.out.print("Username: ");
        username = scanner.nextLine();

        System.out.print("Password: ");
        password = scanner.nextLine();

        if(utilizadores.containsKey(username) && utilizadores.get(username).equals(password)) {
            System.out.println("Login efetuado com sucesso, a redirecionar:");
        } else {
            System.out.println("Credenciais inválidas, tente novamente:");
        }
    }

    public static void clearScreen() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
}

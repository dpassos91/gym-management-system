package Os.Maiores;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


public class GestaoGinasio {

    // Atributos
    private String username;
    private String password;
    private static final Logger logger =
            LogManager.getLogger("LoggerGinasio");

// Construtores

    // Métodos
    public void exibirLogin() {

        Scanner scanner = new Scanner(System.in);
        setUtilizadores(utilizadores);
        logger.info("Starting Main");
        System.out.println("Bem-vindo ao Ginásio");
        System.out.print("Credenciais existentes:" + utilizadores + "\n");
        System.out.println("Introduza as suas credenciais:");

        System.out.print("Username: ");
        username = scanner.nextLine();
        // Introduzir verificação se username existe.

        System.out.print("Password: ");
        password = scanner.nextLine();
        // Introduzir verificação da password.

        System.out.println("Login efetuado com sucesso, a redirecionar:");
        scanner.nextLine();
        logger.info("Login username: " + username + " efetuado com sucesso");


        clearScreen();
        System.out.println("Bem vindo ao menu de utilizador:");
        scanner.nextLine();

        System.out.println("a testar erro...");

        Utilizador utilizador = new Utilizador("Carlos","senha","nomedele","216656427");
        logger.info(utilizador.getNIF());
        try {
            System.out.println(5 / 0);
        } catch (ArithmeticException e) {
            logger.error("Mensagem de erro: BURACO NEGRO, impossível continuar por divisão por zero...{}", e.getMessage(), e);
            System.out.println("Mensagem de erro, divisão por zero println");
        }


    }

    public static void clearScreen() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    // Instanciar Hashmaps para guardar os utilizadores
    HashMap<String, String> utilizadores = new HashMap<>();

    public void setUtilizadores(HashMap<String, String> utilizadores) {
        this.utilizadores = utilizadores;
        utilizadores.put("Filipe", "12345");
        utilizadores.put("Diogo", "12345");
    }


}


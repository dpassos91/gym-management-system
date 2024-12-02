package Os.Maiores;

import java.util.Scanner;

public class GestaoGinasio {

// Atributos
    private String username;
    private String password;

// Construtores

// Métodos
public void exibirLogin(){

    Scanner scanner = new Scanner(System.in);
    System.out.println("Bem-vindo ao Ginásio");
    System.out.println("Introduza as suas credenciais:");
    System.out.print("Username: ");
    username= scanner.nextLine();
    // Introduzir verificação se username existe.

    System.out.print("Password: ");
    password=scanner.nextLine();
    // Introduzir verificação da password.

    System.out.println("Login efetuado com sucesso, a redirecionar:");
    scanner.nextLine();


    clearScreen();
    System.out.println("Bem vindo ao menu de utilizador:");

}
    public static void clearScreen() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
}


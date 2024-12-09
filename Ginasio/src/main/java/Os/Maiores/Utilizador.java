package Os.Maiores;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Utilizador {
    private String username;
    private String password;
    private String tipo;
    private String nome;
    private String NIF;
    protected Scanner sc;

    public Utilizador(){

    }

    public Utilizador(String username, String password, String tipo, String nome, String NIF, Scanner sc) {
        this.username = username;
        this.password = password;
        this.tipo = tipo;
        this.nome = nome;
        this.NIF = NIF;
        this.sc = sc;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getTipo() {
        return tipo;
    }

    public String getNome() {
        return nome;
    }

    public String getNIF() {
        return NIF;
    }

    // Mét0do para ler e validar a opção escolhida
    public int leOpcao(Scanner sc, int maxOpcao) {
        int opcao = 0;
        while (true) {
            try {
                opcao = sc.nextInt();
                sc.nextLine();  // Limpa buffer de entrada após ler o número
                if (opcao >= 1 && opcao <= maxOpcao) {
                    return opcao;
                } else {
                    System.out.println("Opção inválida. Por favor, escolha uma opção entre 1 e " + maxOpcao + ".");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, escolha uma opção entre 1 e " + maxOpcao + ".");
                sc.nextLine();  // Descarta a entrada incorreta
            }
        }
    }
}


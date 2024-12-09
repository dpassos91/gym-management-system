package Os.Maiores;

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
}


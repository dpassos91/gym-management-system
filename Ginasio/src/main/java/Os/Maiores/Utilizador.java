package Os.Maiores;

public class Utilizador {
    private String username;
    private String password;
    private String nome;
    private String NIF;
    private String codigoUtilizador;
    private static int numUtilizador = 0;

    public Utilizador(){

    }

    public Utilizador(String username, String password, String nome, String NIF) {
        this.username = username;
        this.password = password;
        this.nome = nome;
        this.NIF = NIF;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getNome() {
        return nome;
    }

    public String getNIF() {
        return NIF;
    }
}


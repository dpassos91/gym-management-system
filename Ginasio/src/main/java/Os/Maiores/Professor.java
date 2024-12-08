package Os.Maiores;

public class Professor extends Utilizador {

    public Professor(String username, String password, String tipo, String nome, String NIF) {
        super(username, password, tipo, nome, NIF);
    }

    protected void menuProfessor() {
        System.out.println("Bem-vindo(a) Professor(a)!");
    }
}

package Os.Maiores;

public class Aluno extends Utilizador {

    public Aluno(String username, String password, String tipo, String nome, String NIF) {
        super(username, password, tipo, nome, NIF);
    }

    protected void menuAluno() {
        System.out.println("Bem-vindo(a) aluno(a)!");
    }
}

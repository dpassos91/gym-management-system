package Os.Maiores;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.InputMismatchException;
import java.util.Scanner;

public abstract class Utilizador {
    private static final Map<String, Integer> contadorIDPorClasse = new HashMap<>();
    private String id;
    private String username;
    private String password;
    private String tipo;
    private String nome;
    private int NIF;
    protected Scanner sc;
    //private static int contadorID = 0;

    public Utilizador(String username, String password, String tipo, String nome, String NIF, Scanner sc) {
        this.username = username;
        this.password = password;
        this.tipo = tipo;
        this.nome = nome;
        this.NIF = Integer.parseInt(NIF);
        this.sc = sc;
        this.id = gerarID();
    }

    public Utilizador(JSONObject jsonObject, Scanner sc){
        this.username = jsonObject.getString("username");
        this.password = jsonObject.getString("username");
        this.tipo = jsonObject.getString("username");
        this.nome = jsonObject.getString("username");
        this.NIF = jsonObject.getInt("NIF");
        this.username = jsonObject.getString("username");
        this.sc = sc;
        this.id = gerarID();
    }

    protected synchronized String gerarID() {
        String className = getClass().getSimpleName();
        // Incrementa o contador para a classe
        int novoId = contadorIDPorClasse.getOrDefault(className, 0) + 1;
        contadorIDPorClasse.put(className, novoId);

        String prefix = className.substring(0, 1).toUpperCase();
        return prefix + String.format("%03d", novoId);
    }
    //protected String generateID() {
    //  String className = getClass().getSimpleName();  // Obtém o nome da classe
    //String prefix = className.substring(0, 1).toUpperCase();  // Usa a primeira letra do nome da classe
    //return prefix + String.format("%03d", ++contadorID);  // Combina com o contador para formar o ID
    //}

    public String getID() {
        return id;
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

    public int getNIF() {
        return NIF;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Mét0do para ler e validar a opção escolhida
    public int leOpcao(Scanner sc, int maxOpcao) {
        int opcao = 0;
        while (true) {
            try {
                opcao = new VerificadorInputs().verificaInputInt(sc);
                //sc.nextLine();  // Limpa buffer de entrada após ler o número
                if (opcao >= 1 && opcao <= maxOpcao) {
                    return opcao;
                } else {
                    System.out.println("Opção inválida. Por favor, escolha uma opção entre 1 e " + maxOpcao + ":");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, escolha uma opção entre 1 e " + maxOpcao + ":");
                sc.nextLine();  // Descarta a entrada incorreta
            }
        }
    }

    // Mét0do para consulta geral de aulas
    public void consultaGeralAulas(GestaoGinasio ginasio) {
        for (Aula aula : ginasio.aulas) {
            System.out.println("Nome" + aula);
        }

    }

    // Mét0do para alteração de própria password
    public void alterarPassword() {
        System.out.print("Digite a sua password actual: ");
        String password = sc.nextLine();

        // Confirmação da password actual
        if (password.equals(this.password)) {
            System.out.println("Password actual confirmada.");
            System.out.print("Digite a sua nova password: ");
            String novaPassword = sc.nextLine();

            // Confirmação nova password
            System.out.print("Confirme a nova password: ");
            String confirmaPassword = sc.nextLine();
            if (novaPassword.equals(confirmaPassword)) {
                this.password = novaPassword;
                System.out.println("Password alterada com sucesso.");
            } else {
                System.out.println("As passwords introduzidas não são coincidentes.");
            }
        } else {
            System.out.println("Password actual incorreta.");
        }
    }

    @Override
    public String toString() {
        return "Utilizador{" +
                "id='" + id + '\'' +
                ", username='" + username + '\'' +
                ", tipo='" + tipo + '\'' +
                ", nome='" + nome + '\'' +
                '}';
    }
}


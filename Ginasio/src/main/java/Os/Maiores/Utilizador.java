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
        this.password = jsonObject.getString("password");
        this.tipo = jsonObject.getString("tipo");
        this.nome = jsonObject.getString("nome");
        this.NIF = jsonObject.getInt("NIF");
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

    // Mét0do para ler e validar horas
    public int leHoraAula(Scanner sc) {
        int hora = 0;
        boolean entradaValida = false;

        while (!entradaValida) {
            try {
                hora = sc.nextInt();  // Tenta ler a entrada como um inteiro
                if (hora >= 7 && hora <= 21) {
                    entradaValida = true;  // A entrada é válida, sai do loop
                } else {
                    // A hora está fora do intervalo permitido
                    System.out.println("Hora escolhida inválida! As aulas ocorrem entre as 7h e as 21h.");
                    System.out.print("Por favor, insira uma hora válida: ");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida.");
                sc.next();  // Consome a entrada incorreta para limpar o buffer
                System.out.print("Por favor, insira uma hora válida: ");
            }
        }
        return hora;
    }

    // Mét0do para ler e validar minutos
    // POR IMPLEMENTAR

    // Mét0do para consulta geral de aulas
    /*protected void consultaGeralAulas(GestaoGinasio ginasio) {
        for (Aula aula : ginasio.aulas) {
            System.out.println("Consulta geral de aulas");
            System.out.println(aula.toString());
        }
    }*/

    // Mét0do abstrato para ser sobrescrito
    public abstract void consultaGeralAulas();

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


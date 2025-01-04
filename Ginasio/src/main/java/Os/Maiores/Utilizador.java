package Os.Maiores;

import lombok.Getter;
import lombok.Setter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.InputMismatchException;
import java.util.Scanner;

public abstract class Utilizador {
    private static final Map<String, Integer> contadorIDPorClasse = new HashMap<>();
    @Getter
    private String id;
    @Getter
    @Setter
    private String username;
    @Getter
    @Setter
    private String password;
    @Getter
    private String tipo;
    @Getter
    private String nome;
    @Getter
    private int NIF;


    //private static int contadorID = 0;

//    public Utilizador(String username, String password, String tipo, String nome, String NIF, Scanner sc) {
//        this.username = username;
//        this.password = password;
//        this.tipo = tipo;
//        this.nome = nome;
//        this.NIF = Integer.parseInt(NIF);
//        this.sc = sc;
//        this.id = gerarID();
//    }

    public Utilizador(JSONObject jsonObject){
        this.username = jsonObject.getString("username");
        this.password = jsonObject.getString("password");
        this.tipo = jsonObject.getString("tipo");
        this.nome = jsonObject.getString("nome");
        this.NIF = jsonObject.getInt("NIF");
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

    // Mét0do para ler e validar a opção escolhida
    public int leOpcao(int maxOpcao) {
        int opcao;
        while (true) {
            try {
                opcao = new VerificadorInputs().verificaInputInt();
                if (opcao >= 1 && opcao <= maxOpcao) {
                    return opcao;
                } else {
                    System.out.println("Opção inválida. Por favor, escolha uma opção entre 1 e " + maxOpcao + ":");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, escolha uma opção entre 1 e " + maxOpcao + ":");
                //sc.nextLine();  // Descarta a entrada incorreta
            }
        }
    }

    // Mét0do para ler e validar horas
    public int leHoraAula() {
        int hora = 0;
        boolean entradaValida = false;

        while (!entradaValida) {
            try {
                hora = new VerificadorInputs().verificaInputInt();;  // Tenta ler a entrada como um inteiro
                if (hora >= 7 && hora <= 21) {
                    entradaValida = true;  // A entrada é válida, sai do loop
                } else {
                    // A hora está fora do intervalo permitido
                    System.out.println("Hora escolhida inválida! As aulas ocorrem entre as 7h e as 21h.");
                    System.out.print("Por favor, insira uma hora válida: ");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida.");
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
    /*public void alterarPassword() {
        System.out.print("Digite a sua password actual: ");
        final Logger logger =
                LogManager.getLogger("LoggerGinasio");
        try(Scanner scanner = new Scanner(System.in)){
            String password = scanner.nextLine();

            // Confirmação da password actual
            if (password.equals(this.password)) {
                System.out.println("Password actual confirmada.");
                System.out.print("Digite a sua nova password: ");
                String novaPassword = scanner.nextLine();

                // Confirmação nova password
                System.out.print("Confirme a nova password: ");
                String confirmaPassword = scanner.nextLine();
                if (novaPassword.equals(confirmaPassword)) {
                    this.password = novaPassword;
                    System.out.println("Password alterada com sucesso.");
                } else {
                    System.out.println("As passwords introduzidas não são coincidentes.");
                }
            } else {
                System.out.println("Password actual incorreta.");
            }
        } catch(Exception e){
            logger.error("Erro ao ler da consola");
            throw new RuntimeException();
        }
    }*/

    public void alterarPassword() {
        System.out.print("Digite a sua password atual: ");
        //TODO
        // O que é este Logger logger?
        final Logger logger =
                LogManager.getLogger("LoggerGinasio");
        Scanner scanner = Ginasio.getInstance().getScanner();
        try {
            String password = scanner.nextLine();

            // Confirmação da password atual
            if (password.equals(this.password)) {
                System.out.println("Password atual confirmada.");
                System.out.print("Digite a sua nova password: ");
                String novaPassword = scanner.nextLine();

                // Confirmação nova password
                System.out.print("Confirme a nova password: ");
                String confirmaPassword = scanner.nextLine();
                if (novaPassword.equals(confirmaPassword)) {
                    this.password = novaPassword;
                    System.out.println("Password alterada com sucesso.");
                } else {
                    System.out.println("As passwords introduzidas não são coincidentes.");
                }
            } else {
                System.out.println("Password atual incorreta.");
            }
        } catch(Exception e){
            logger.error("Erro ao ler da consola", e);
            throw new RuntimeException("Erro ao tentar alterar a password.", e);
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


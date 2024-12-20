package Os.Maiores;

import java.util.Scanner;

public class Aluno extends Utilizador {
    private Subscricao subscricao;

    public Aluno(String username, String password, String tipo, String nome, String NIF, Subscricao subscricao, Scanner sc) {
        super(username, password, tipo, nome, NIF, sc);
        this.subscricao = subscricao;
    }

    // Getter para a Subscricao
    public Subscricao getSubscricao() {
        return subscricao;
    }

    // Setter para a Subscricao, permite alterar a subscrição do aluno
    public void setSubscricao(Subscricao subscricao) {
        this.subscricao = subscricao;
    }

    // Mét0do de Menu de Aluno
    protected void menuAluno(GestaoGinasio ginasio) {
        Scanner sc = new Scanner(System.in);
        boolean continua = true;

        System.out.println("Bem-vindo(a) " + ginasio.utilizadorActual.getNome() + "!");
        System.out.println(ginasio.utilizadorActual.getID());

        while (continua) {
            System.out.println("O que deseja fazer?");
            System.out.println("1. Gestão de Conta");
            System.out.println("2. Gestão Aulas");
            System.out.println("3. Gestão Financeira");
            System.out.println("4. Logout\n");
            System.out.print("Escolha uma opção: ");

            int opcao = leOpcao(sc, 4);

            switch (opcao) {
                case 1:
                    GestaoGinasio.clearScreen();
                    menuAlunoGestaoConta(ginasio);
                    break;
                case 2:
                    GestaoGinasio.clearScreen();
                    menuAlunoGestaoAulas(ginasio);
                    break;
                case 3:
                    System.out.println();
                    System.out.println("Gestão Financeira em manutenção. Boas festas!");
                    break;
                case 4:
                    GestaoGinasio.clearScreen();
                    ginasio.logout();
                    continua = false; // Encerra o loop
                    continue; // Salta para a verificação final sem perguntar se quer continuar
            }

            if (!continua) {
                break;
            }

            // Condição para voltar ao início do menu ou para sair do programa
            System.out.println();
            System.out.print(ginasio.utilizadorActual.getNome() +
                    ", deseja efectuar mais alguma operação? (sim/não): ");
            String resposta = sc.nextLine().toLowerCase();


            while (!resposta.equals("não") && !resposta.equals("sim")) {
                System.out.print("Resposta inválida. Por favor, responda com 'sim' ou 'não': ");
                resposta = sc.nextLine().toLowerCase();
            }

            GestaoGinasio.clearScreen();

            if (resposta.equals("não")) {
                continua = false;
                GestaoGinasio.clearScreen();
                System.out.println("Obrigado por utilizar os nossos serviços :)");
                ginasio.logout();
            }
        }
    }

    protected void menuAlunoGestaoConta(GestaoGinasio ginasio) {
        System.out.println(" == GESTÃO DE CONTA == ");
        System.out.println();
        System.out.println("1. Alterar Password");
        System.out.println("2. Voltar atrás");
        System.out.println();
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(sc, 2);

        switch (opcao) {
            case 1:
                GestaoGinasio.clearScreen();
                System.out.println("Inserir método alterarPassword() da classe abstrata Utilizador");
                break;
            case 2:
                System.out.println("A voltar atrás...");
                GestaoGinasio.clearScreen();
                menuAluno(ginasio);
                break;
        }
    }

    protected void menuAlunoGestaoAulas(GestaoGinasio ginasio) {
        System.out.println(" == GESTÃO DE AULAS == ");
        System.out.println();
        System.out.println("1. Agender sessões de Aulas");
        System.out.println("2. Visualizar Aulas em que está inscrito");
        System.out.println("3. Consulta Geral de Aulas");
        System.out.println("4. Voltar atrás");
        System.out.println();
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(sc, 4);

        switch (opcao) {
            case 1:
                GestaoGinasio.clearScreen();
                System.out.println("== Agendar Sessões de Aulas ==");
                System.out.println(); // Verificar subscrição do aluno para saber se pode inscrever-se em aulas
                System.out.println(); // Inserir mét0do para ver aulas com vagas disponíveis
                System.out.println(); // Pedir escolha da aula em que se quer inscrever
                System.out.println(); // Caso não tenha atingido o limite da aulas inscrito, prosseguir com a inscrição
                break;

            case 2:
                GestaoGinasio.clearScreen();
                System.out.println("Aulas em que está inscrito");
                System.out.println(); // Mét0d0 que lista aulas em que o aluno está inscrito
                System.out.println(); // Met0do Perguntar se quer cancelar alguma inscrição
                break;

            case 3:
                GestaoGinasio.clearScreen();
                System.out.println("Consulta Geral de Aulas");
                System.out.println();
                consultaGeralAulas(ginasio);
                // Met0do que lista todas as aulas no sistema (Ponderar se mostra a disponibilidade de vagas à frente)
                System.out.println(); // (Implementar?) Questionar se deseja inscrever em alguma aula livre
                break;

            case 4:
                System.out.println("A voltar atrás...");
                GestaoGinasio.clearScreen();
                menuAluno(ginasio);
                break;


        }

    }
}

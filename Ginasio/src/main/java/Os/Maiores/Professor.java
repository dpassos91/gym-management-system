package Os.Maiores;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Professor extends Utilizador {
    double salarioBase;
    protected GestaoGinasio ginasio;
    //double premio = nº de alunos * 0.50;

    public Professor(String username, String password, String tipo, String nome, String NIF, Scanner sc) {
        super(username, password, tipo, nome, NIF, sc);
        salarioBase = 2400.00;

    }

    // Mét0do EXPERIMENTAL para consulta de aulas mediante a classe
    @Override
    public void mostrarDetalhesDasAulas() {
        List<Aula> aulas = ginasio.getAulas();
        for (Aula aula : aulas) {
            System.out.println("Aula: " + aula.tipoAula.getNomeAula() +
                    ", Horário: " + aula.getHorario() +
                    ", Professor: " + aula.getProfessor().getNome());
            System.out.print("Alunos Inscritos: ");
            for (Aluno aluno : aula.getAlunosInscritos()) {
                System.out.print(aluno.getNome() + ", ");
            }
            System.out.println();  // Nova linha após listar alunos
        }
    }

    protected void menuProfessor(GestaoGinasio ginasio) {
        boolean continua = true;

        System.out.println("Bem-vindo(a) " + ginasio.utilizadorActual.getNome() + "!");
        System.out.println(ginasio.utilizadorActual.getID());

        while (continua) {
            System.out.println("O que deseja fazer?");
            System.out.println("1. Gestão de Conta");
            System.out.println("2. Gestão Aulas");
            System.out.println("3. Gestão Financeira");
            System.out.println("4. Logout");
            System.out.print("Escolha uma opção: ");

            int opcao = leOpcao(sc, 4);


            switch (opcao) {
                case 1:
                    GestaoGinasio.clearScreen();
                    menuProfessorGestaoConta(ginasio);
                    break;
                case 2:
                    GestaoGinasio.clearScreen();
                    menuProfessorGestaoAulas(ginasio);
                    break;
                case 3:
                    GestaoGinasio.clearScreen();
                    menuProfessorGestaoFinanceira(ginasio);
                    break;
                case 4:
                    GestaoGinasio.clearScreen();
                    ginasio.logout();
                    continua = false; // Encerra o loop
                    continue; // Salta para a verificação final sem perguntar se quer continuar
            }

            if (!continua) {
                break; // Se já decidido para sair, saia do loop
            }

            // Condição para voltar ao início do menu ou para sair do programa
            System.out.println();
            System.out.print(ginasio.utilizadorActual.getNome() +
                    ", deseja fazer mais alguma operação? (sim/não): ");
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

    protected void menuProfessorGestaoConta(GestaoGinasio ginasio) {
        System.out.println("GESTÃO DE CONTA");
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
                menuProfessor(ginasio);
                break;
        }
    }

    protected void menuProfessorGestaoAulas(GestaoGinasio ginasio) {
        System.out.println("GESTÃO DE AULAS");
        System.out.println();
        System.out.println("1. Marcar presenças em Aulas");
        System.out.println("2. Consulta Geral de Aulas");
        System.out.println("3. Voltar atras");
        System.out.println();
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(sc, 4);

        switch (opcao) {
            case 1:
                GestaoGinasio.clearScreen();
                System.out.println(); // Mét0do para marcar presenças
                break;

            case 2:
                GestaoGinasio.clearScreen();
                System.out.println("Consulta Geral de Aulas");
                consultaGeralAulas(ginasio);
                System.out.println(); // Met0do que lista todas as aulas no sistema (Ponderar se mostra a disponibilidade de vagas à frente)
                System.out.println(); // (Implementar?) Questionar se deseja inscrever em alguma aula livre
                break;

            case 3:
                GestaoGinasio.clearScreen();
                System.out.println("A voltar atrás...");
                menuProfessor(ginasio);
                break;

        }
    }

    protected void menuProfessorGestaoFinanceira(GestaoGinasio ginasio) {
        System.out.println("GESTÃO FINANCEIRA");
        System.out.println();
        System.out.println("1. Consultar salário");
        System.out.println("2. Voltar atrás");
        System.out.println();
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(sc, 2);

        switch (opcao) {
            case 1:
                GestaoGinasio.clearScreen();
                consultaProfessorSalario(ginasio);
                break;
            case 2:
                System.out.println("A voltar atrás...");
                GestaoGinasio.clearScreen();
                menuProfessor(ginasio);
                break;
        }
    }

    protected void consultaProfessorSalario(GestaoGinasio ginasio) {

        List<Aluno> alunosList = new ArrayList<>();

        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = ginasio.getUtilizadores();

        // Itera sobre todos os utilizadores e filtrar apenas os alunos
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Aluno) {
                alunosList.add((Aluno) utilizador);
            }
        }

        GestaoGinasio.clearScreen();
        double bonusSalarial = (double) ginasio.utilizadores.size() / 2; //Está a dividir por 2 por causa do par hashmap (String, Utilizador)
        double salarioFinal = salarioBase + bonusSalarial;
        System.out.println("CONSULTA DE SALÁRIO ACTUAL");
        System.out.println();
        System.out.println("Salário bruto: " + salarioBase + "€ (base)");
        System.out.println("Bonus Salarial: " + bonusSalarial + "€ (0.50€ multiplicado por " + alunosList.size() + " alunos.");
        System.out.println("Salário final: " + salarioFinal + "€"); // Met0do de consulta de salário
        System.out.println();
    }
}

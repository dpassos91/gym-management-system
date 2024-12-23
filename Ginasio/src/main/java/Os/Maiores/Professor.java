package Os.Maiores;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Professor extends Utilizador {
    double salarioBase;
    protected GestaoGinasio ginasio;

    //TODO
    // USAR BIGDECIMAL em vez de double, permite usar com exatidão duas casas decimais
    //double premio = nº de alunos * 0.50;

    public Professor(String username, String password, String tipo, String nome, String NIF, GestaoGinasio ginasio, Scanner sc) {
        super(username, password, tipo, nome, NIF, sc);
        salarioBase = 2400.00;
        this.ginasio = ginasio;
    }

    public Professor(JSONObject jsonObject, Scanner sc) {
        super(jsonObject, sc);
        this.salarioBase = 2400d;
    }

    // Mét0do EXPERIMENTAL para consulta de aulas mediante a classe
    @Override
    public void consultaGeralAulas() {
        List<Aula> aulas = ginasio.getAulas();
        for (Aula aula : aulas) {
            System.out.println(aula.toString());
            System.out.print("Alunos Inscritos: ");
            System.out.println();
            for (Aluno aluno : aula.getAlunosInscritos(ginasio.utilizadorActual)) {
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
            System.out.println("\n" + ginasio.utilizadorActual.getNome() + ", deseja efectuar mais alguma operação?");
            System.out.println("1. Sim");
            System.out.println("2. Não");
            System.out.print("Escolha uma opção: ");
            int resposta = leOpcao(sc, 2);

            if (resposta == 2) {
                ginasio.logout();
                continua = false;
                System.out.println("Obrigado por utilizar os nossos serviços :)");
            }

            if (continua) {
                GestaoGinasio.clearScreen();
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
                consultaGeralAulas();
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

package com.ginasio;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Professor extends Utilizador {
    double salarioBase;

    //TODO
    // USAR BIGDECIMAL em vez de double, permite usar com exatidão duas casas decimais
    //double premio = nº de alunos * 0.50;

    public Professor(JSONObject jsonObject) {
        super(jsonObject);
        this.salarioBase = 2400d;
    }

    // Mét0do para consulta de aulas mediante a classe
    @Override
    public void consultaGeralAulas() {
        List<Aula> aulas = Ginasio.getInstance().getAulas();
        for (Aula aula : aulas) {
            System.out.println(aula.toString());
            System.out.print("Alunos Inscritos: ");
            System.out.println();
            for (Aluno aluno : aula.getInscricoes()) {
                System.out.print(aluno.getNome() + ", ");
            }
            System.out.println();  // Nova linha após listar alunos
        }
    }

    // Mét0do de menu geral de Professor
    protected void menuProfessor() {
        GestaoGinasio ginasio = Ginasio.getInstance();
        boolean continua = true;

        System.out.printf("Bem-vindo(a) %s!%n", this.getNome());
        System.out.println(ginasio.getUtilizadorActual().getId());

        while (continua) {
            System.out.println("O que deseja fazer?");
            System.out.println("1. Gestão de Conta");
            System.out.println("2. Gestão Aulas");
            System.out.println("3. Gestão Financeira");
            System.out.println("4. Logout");
            System.out.print("Escolha uma opção: ");

            int opcao = leOpcao(4);


            switch (opcao) {
                case 1 -> {
                    GestaoGinasio.clearScreen();
                    menuProfessorGestaoConta();
                }
                case 2 -> {
                    GestaoGinasio.clearScreen();
                    menuProfessorGestaoAulas();
                }
                case 3 -> {
                    GestaoGinasio.clearScreen();
                    menuProfessorGestaoFinanceira();
                }
                case 4 -> {
                    GestaoGinasio.clearScreen();
                    ginasio.logout();
                    continua = false; // Encerra o loop
                    continue; // Salta para a verificação final sem perguntar se quer continuar
                }
            }

            // Condição para voltar ao início do menu ou para sair do programa
            System.out.printf("\n%s, deseja efectuar mais alguma operação?%n", this.getNome());
            System.out.println("1. Sim");
            System.out.println("2. Não");
            System.out.print("Escolha uma opção: ");
            int resposta = leOpcao(2);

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
//TODO
    // Mét0do de menu para gestão de conta
    protected void menuProfessorGestaoConta() {
        System.out.println("GESTÃO DE CONTA");
        System.out.println();
        System.out.println("1. Alterar Password");
        System.out.println("2. Voltar atrás");
        System.out.println();
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(2);

        switch (opcao) {
            case 1:
                GestaoGinasio.clearScreen();
                System.out.println("Inserir método alterarPassword() da classe abstrata Utilizador");
                break;
            case 2:
                System.out.println("A voltar atrás...");
                GestaoGinasio.clearScreen();
                menuProfessor();
                break;
        }
    }

    // Mét0do de menu para gestão de aulas
    protected void menuProfessorGestaoAulas() {
        System.out.println("GESTÃO DE AULAS");
        System.out.println();
        System.out.println("1. Marcar presenças em Aulas");
        System.out.println("2. Consulta Geral de Aulas");
        System.out.println("3. Voltar atras");
        System.out.println();
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(4);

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
                menuProfessor();
                break;

        }
    }

    // Mét0do de menu para gestão financeira
    protected void menuProfessorGestaoFinanceira() {
        GestaoGinasio ginasio = Ginasio.getInstance();
        System.out.println("GESTÃO FINANCEIRA");
        System.out.println();
        System.out.println("1. Consultar salário");
        System.out.println("2. Voltar atrás");
        System.out.println();
        System.out.print("Escolha uma opção: ");

        int opcao = leOpcao(2);

        switch (opcao) {
            case 1:
                GestaoGinasio.clearScreen();
                consultaProfessorSalario();
                break;
            case 2:
                System.out.println("A voltar atrás...");
                GestaoGinasio.clearScreen();
                menuProfessor();
                break;
        }
    }

    // Mét0do para consulta de salário do Professor
    protected void consultaProfessorSalario() {
        GestaoGinasio ginasio = Ginasio.getInstance();
        List<Aluno> alunosList = new ArrayList<>();

        // Acesso ao hashmap de utilizadores para encontrar o aluno
        HashMap<String, Utilizador> utilizadores = ginasio.getUtilizadores();

        // Itera sobre todos os utilizadores e filtrar apenas os alunos
        for (Utilizador utilizador : utilizadores.values()) {
            if (utilizador instanceof Aluno) {
                alunosList.add((Aluno) utilizador);
            }
        }

        //TODO
        // Só pode assumir o prémio se a quantidade de alunos no ginásio for superior a 50.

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

    // Mét0do que converte informações de Professor para formato JSON
    public JSONObject toJSONObject() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("username", this.getUsername());
        jsonObject.put("password", this.getPassword());
        jsonObject.put("tipo", this.getTipo());
        jsonObject.put("nome", this.getNome());
        jsonObject.put("NIF", this.getNIF());
        jsonObject.put("id", this.getId());
        return jsonObject;
    }
}

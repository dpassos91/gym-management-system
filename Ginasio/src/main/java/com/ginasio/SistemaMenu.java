package com.ginasio;

import org.json.JSONObject;

import java.time.LocalDate;

public class SistemaMenu {
    private static Recepcionista recepcionista; // Dependência no Recepcionista
    private static Professor professor;
    private static Aluno aluno;

    // Injeção de dependências
    public SistemaMenu(Recepcionista recepcionista){
        this.recepcionista=recepcionista;
    }

    public SistemaMenu(Professor professor){
        this.professor=professor;
    }

    public SistemaMenu(Aluno aluno){
        this.aluno=aluno;
    }

    public SistemaMenu() {

    }

    public static void main(String[] args) {

        //TODO verificar problema nos construtores dos Utilizadores
        // inventei aquilo do "new JSONObject abaixo! foi a única maneira do gajo parar de chorar!
        Recepcionista recepcionista = new Recepcionista(new JSONObject());
        Professor professor = new Professor(new JSONObject());
        double saldoDivida = aluno.getSaldoDivida();
        Aluno aluno = new Aluno(new JSONObject(),new Subscricao(new JSONObject()), LocalDate.now(), saldoDivida);


        // Passa a instância ao menu para contexto consoante o utilizador
        SistemaMenu sistemaMenuRecep = new SistemaMenu(recepcionista);
        SistemaMenu sistemaMenuProf = new SistemaMenu(professor);
        SistemaMenu sistemaMenuAluno = new SistemaMenu(aluno);

        // Cria menu principal e executa-o
        Menu menuPrincipal = criarMenuPrincipal();
        menuPrincipal.executar();
    }

    private static Menu criarMenuPrincipal() {
        Menu menuPrincipal = new Menu("Menu Principal");

        // Adiciona submenus
        menuPrincipal.adicionarSubmenu("Gestão Utilizadores", criarMenuGestaoUtilizadores());
        menuPrincipal.adicionarSubmenu("Gestão Aulas", criarMenuGestaoAulas());
        menuPrincipal.adicionarSubmenu("Gestão Financeira", criarMenuGestaoFinanceira());

        // Opção que invoca mét0do
        menuPrincipal.adicionarOpcao("Consultar Estatísticas", recepcionista::exibirEstatisticas);
        menuPrincipal.adicionarOpcao("Alterar Password111111");
        return menuPrincipal;
    }

    private static Menu criarMenuGestaoUtilizadores() {
        Menu menuGestaoUtilizadores = new Menu("Gestão Utilizadores");
        menuGestaoUtilizadores.adicionarOpcao("Listar Alunos", recepcionista::listarAlunos);
        menuGestaoUtilizadores.adicionarSubmenu("Pesquisar Alunos", criarMenuPesquisaAlunos());
        menuGestaoUtilizadores.adicionarSubmenu("Gerir Alunos", criarMenuGerirAlunos());
        menuGestaoUtilizadores.adicionarOpcao("Registo de Novos Utilizadores");
        menuGestaoUtilizadores.adicionarOpcao("Listar Professores");
        menuGestaoUtilizadores.adicionarOpcao("Listar Recepcionistas");
        menuGestaoUtilizadores.adicionarOpcao("Actualizar Password Utilizadores");
        return menuGestaoUtilizadores;
    }

    private static Menu criarMenuPesquisaAlunos() {
        Menu menuPesquisaAlunos = new Menu("Pesquisar Alunos");
        menuPesquisaAlunos.adicionarOpcao("Pesquisar aluno por nome");
        menuPesquisaAlunos.adicionarOpcao("Pesquisar aluno por NIF");
        return menuPesquisaAlunos;
    }

    private static Menu criarMenuGerirAlunos() {
        Menu menuGerirAlunos = new Menu("Gerir Alunos");
        menuGerirAlunos.adicionarOpcao("Alterar subscrição de aluno");
        menuGerirAlunos.adicionarOpcao("Alterar username de aluno");
        menuGerirAlunos.adicionarOpcao("Cancelar conta de aluno");
        return menuGerirAlunos;
    }

    private static Menu criarMenuGestaoAulas() {
        Menu menuGestaoAulas = new Menu("Gestão Aulas");
        // Adicione as opções específicas para gestão de aulas
        return menuGestaoAulas;
    }

    private static Menu criarMenuGestaoFinanceira() {
        Menu menuGestaoFinanceira = new Menu("Gestão Financeira");
        // Adicione as opções específicas para gestão financeira
        return menuGestaoFinanceira;
    }
}

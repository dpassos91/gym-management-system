package com.ginasio;

import org.json.JSONObject;

import java.time.LocalDate;

/**
 * SistemaMenu é responsável por criar e gerir o menu principal e
 * os submenus associados da aplicação. Atua como o ponto central
 * para inicializar a aplicação e gerir o contexto do utilizador com
 * base no seu papel designado (Rececionista, Professor ou Aluno).
 *
 * <p>
 * Esta classe inclui utilitários para criar submenus específicos, como
 * Gestão de Utilizadores, Gestão de Aulas e Gestão Financeira. Além disso,
 * fornece o mecanismo para executar o menu principal da aplicação.
 * </p>
 *
 * <p>
 * Principais funcionalidades:
 * </p>
 * <ul>
 * <li>Injeta dependências específicas de papéis através de construt0res.</li>
 * <li>Cria dinamicamente submenus e opções com base nos requisitos da aplicação.</li>
 * <li>Gere interações dos utilizadores e delega tarefas aos respetivos manipuladores.</li>
 * </ul>
 */
public class SistemaMenu {
    private static Recepcionista recepcionista; // Dependência no Recepcionista
    private static Professor professor;
    private static Aluno aluno;

    /**
     * Construt0r que inicializa o SistemaMenu com uma instância de Rececionista.
     *
     * <p>
     * @param 'rececionista' a instância de Rececionista a ser injetada no SistemaMenu.
     * </p>
     */
    // Injeção de dependências
    public SistemaMenu(Recepcionista recepcionista){
        this.recepcionista=recepcionista;
    }

    /**
     * Construt0r que inicializa o SistemaMenu com uma instância de Professor.
     *
     * <p>
     * @param professor a instância de Professor a ser injetada no SistemaMenu.
     * </p>
     */
    public SistemaMenu(Professor professor){
        this.professor=professor;
    }

    /**
     * Construt0r que inicializa o SistemaMenu com uma instância de Aluno.
     *
     * <p>
     * @param aluno a instância de Aluno a ser injetada no SistemaMenu.
     * </p>
     */
    public SistemaMenu(Aluno aluno){
        this.aluno=aluno;
    }

    /**
     * Construt0r padrão para a classe SistemaMenu.
     *
     * <p>
     * Este construt0r inicializa uma nova instância do SistemaMenu
     * sem injetar quaisquer dependências.
     * </p>
     */
    public SistemaMenu() {

    }

    /**
     * O mét0do principal serve como o ponto de entrada da aplicação.
     *
     * <p>
     * Este mét0do inicializa vários componentes da aplicação, incluindo utilizadores
     * e os seus menus associados, e executa o menu principal do sistema.
     * </p>
     *
     * <p>
     * @param args os argumentos da linha de comandos passados para a aplicação.
     * </p>
     */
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
    /**
     * Cria o menu principal da aplicação, que inclui submenus e opções para gerir estudantes,
     * turmas, operações financeiras e disponibiliza a consulta de dados estatísticos.
     *
     * <p>
     * O menu principal contém o seguinte:
     * </p>
     * <ul>
     *   <li>Submenus para gestão de utilizadores, turmas e operações financeiras.</li>
     *   <li>Opções para consulta de várias estatísticas.</li>
     *   <li>Uma opção adicional para alterar a palavra-passe do utilizador.</li>
     * </ul>
     *
     * <p>
     * @return a instância do menu principal contendo todos os submenus e opções configurados.
     * </p>
     */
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
    /**
     * Cria o menu de gestão "Gestão Utilizadores" com várias opções e submenus para tratar
     * funcionalidades relacionadas com utilizadores no sistema.
     *
     * <p>
     * Este menu inclui opções para listar estudantes, gerir e pesquisar estudantes,
     * registar novos utilizadores e listar outros papéis, como professores e rececionistas,
     * bem como atualizar palavras-passe de utilizadores.
     * </p>
     *
     * <p>
     * Os seguintes componentes são adicionados ao menu:
     * </p>
     * <ul>
     *   <li>Opção para listar estudantes, invocando o mét0do do rececionista para exibir todos os estudantes.</li>
     *   <li>Submenus para pesquisar e gerir estudantes.</li>
     *   <li>Opções adicionais para registar novos utilizadores, listar professores/rececionistas
     *       e atualizar palavras-passe de utilizadores.</li>
     * </ul>
     *
     * <p>
     * @return a instância do menu de gestão de utilizadores configurada.
     * </p>
     */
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

    /**
     * Cria um menu especificamente para pesquisar estudantes com opções pré-definidas.
     *
     * <p>
     * O menu inclui opções para pesquisar estudantes pelo nome ou pelo NIF.
     * </p>
     *
     * <p>
     * @return uma instância de Menu configurada com opções para a pesquisa de estudantes.
     * </p>
     */
    private static Menu criarMenuPesquisaAlunos() {
        Menu menuPesquisaAlunos = new Menu("Pesquisar Alunos");
        menuPesquisaAlunos.adicionarOpcao("Pesquisar aluno por nome");
        menuPesquisaAlunos.adicionarOpcao("Pesquisar aluno por NIF");
        return menuPesquisaAlunos;
    }

    /**
     * Cria e configura um menu de gestão para ações relacionadas com estudantes.
     *
     * <p>
     * Este menu contém opções para modificar as inscrições dos estudantes, alterar os nomes de utilizador
     * dos estudantes e cancelar contas de estudantes. Cada opção é adicionada ao menu para que o utilizador
     * possa executar as ações relevantes.
     * </p>
     *
     * <p>
     * @return uma instância configurada da classe Menu que representa o menu "Gerir Alunos".
     * </p>
     */
    private static Menu criarMenuGerirAlunos() {
        Menu menuGerirAlunos = new Menu("Gerir Alunos");
        menuGerirAlunos.adicionarOpcao("Alterar subscrição de aluno");
        menuGerirAlunos.adicionarOpcao("Alterar username de aluno");
        menuGerirAlunos.adicionarOpcao("Cancelar conta de aluno");
        return menuGerirAlunos;
    }

    /**
     * Cria e configura o menu de gestão "Gestão Aulas".
     *
     * <p>
     * O menu é inicializado com o título "Gestão Aulas" e pode ser posteriormente
     * expandido com opções específicas para gerir aulas.
     * </p>
     *
     * <p>
     * @return uma instância configurada da classe Menu que representa o menu "Gestão Aulas".
     * </p>
     */
    private static Menu criarMenuGestaoAulas() {
        Menu menuGestaoAulas = new Menu("Gestão Aulas");
        // Adicione as opções específicas para gestão de aulas
        return menuGestaoAulas;
    }

    /**
     * Cria e inicializa o menu de gestão "Gestão Financeira".
     *
     * <p>
     * O menu é intitulado "Gestão Financeira" e é configurado para incluir opções específicas
     * de gestão financeira que podem ser adicionadas ou ajustadas conforme necessário.
     * </p>
     *
     * <p>
     * @return uma instância configurada da classe Menu que representa o menu "Gestão Financeira".
     * </p>
     */
    private static Menu criarMenuGestaoFinanceira() {
        Menu menuGestaoFinanceira = new Menu("Gestão Financeira");
        // Adicione as opções específicas para gestão financeira
        return menuGestaoFinanceira;
    }
}

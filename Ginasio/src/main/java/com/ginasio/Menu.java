package com.ginasio;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * A classe Menu representa um sistema de menu baseado em texto que permite aos utilizadores
 * navegar por várias opções, executar ações associadas e gerir submenus e menus principais.
 *
 * <p>Esta classe oferece as seguintes funcionalidades:</p>
 * <ul>
 *   <li>Adicionar opções de menu com ou sem ações.</li>
 *   <li>Adicionar submenus associados a opções específicas.</li>
 *   <li>Exibir o menu e executar as opções selecionadas.</li>
 *   <li>Gerir estruturas hierárquicas de menus com relações entre menus principais e subordinados.</li>
 * </ul>
 */
public class Menu {
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_RESET = "\u001B[0m";

    private final String titulo;
    private final List<OpcaoMenu> opcoes = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);
    private Menu menuPai;

    /**
     * Constrói uma nova instância da classe Menu com o título especificado.
     *
     * <p>
     * @param titulo o título do menu a ser exibido.
     * </p>
     */
    public Menu(String titulo) {
        this.titulo = titulo;

    }

    /**
     * Adiciona uma nova opção ao menu com a descrição fornecida.
     *
     * <p>
     * @param descricao a descrição da opção que será adicionada ao menu.
     * </p>
     */
    public void adicionarOpcao(String descricao) {
        opcoes.add(new OpcaoMenu(descricao));
    }

    /**
     * Adiciona uma nova opção ao menu com a descrição fornecida e associa uma ação
     * a ser executada quando a opção for selecionada.
     *
     * <p>
     * @param descricao a descrição da opção que será adicionada ao menu.
     * </p>
     * <p>
     * @param accao a ação a ser executada quando a opção for selecionada.
     * </p>
     */
    public void adicionarOpcao(String descricao, Runnable accao) {
        opcoes.add(new OpcaoMenu(descricao, accao));
    }

    /**
     * Adiciona um submenu ao menu atual, associando uma descrição à nova opção do menu.
     * O submenu é vinculado ao menu atual como o menu pai.
     *
     * <p>
     * @param descricao a descrição da nova opção no menu atual associada ao submenu.
     * </p>
     * <p>
     * @param submenu o submenu que será associado à opção de menu criada.
     * </p>
     */
    public void adicionarSubmenu(String descricao, Menu submenu) {
        submenu.setMenuPai(this);
        opcoes.add(new OpcaoMenu(descricao, submenu));
    }

    /**
     * Executa o menu atual, permitindo ao utilizador navegar pelas suas opções.
     * Este mét0do gere o fluxo de interação com o utilizador, exibindo os itens do menu,
     * capturando a entrada do utilizador e executando as ações associadas.
     *
     * <p>
     * Os utilizadores podem selecionar opções introduzindo o valor numérico correspondente
     * ou sair do menu introduzindo 0. Se o `menuPai` (menu pai) for nulo e o utilizador
     * optar por sair, a sessão do utilizador atual será terminada.
     * </p>
     *
     * <p>
     * Seleções inválidas irão gerar uma mensagem de erro, permitindo ao utilizador
     * tentar novamente até que seja fornecida uma opção válida ou um comando de saída.
     * </p>
     */
    public void executar() {
        int escolha;
        GestaoGinasio.clearScreen();
        do {

            exibir();
            System.out.print("Escolha uma opção: ");
            escolha = scanner.nextInt();
            if (escolha > 0 && escolha <= opcoes.size()) {
                opcoes.get(escolha - 1).executar();
            } else if (escolha != 0) {
                System.out.println("Opção inválida!");
            }
            if(escolha == 0 && menuPai == null){
                Ginasio.getInstance().logout();
            }
        } while (escolha != 0);


    }

    /**
     * Exibe o menu atual na saída padrão.
     *
     * <p>
     * O mét0do exibir apresenta o título do menu e uma lista enumerada das opções disponíveis,
     * utilizando formatações coloridas (ANSI_RED, ANSI_CYAN, ANSI_RESET).
     * </p>
     *
     * <p>
     * Cada opção é precedida pelo número correspondente e inclui a descrição
     * obtida através do mét0do getDescricao das opções.
     * Também exibe uma opção adicional (número 0) que permite ao utilizador sair ou voltar atrás,
     * dependendo se o menu possui ou não um menu pai associado.
     * </p>
     */
    private void exibir() {
        System.out.println(ANSI_RED + "\n=== " + titulo + " ===" + ANSI_RESET);
        for (int i = 0; i < opcoes.size(); i++) {
            System.out.println(ANSI_CYAN + (i + 1) + "." + ANSI_RESET + " " + opcoes.get(i).getDescricao());
        }
        System.out.println(ANSI_CYAN + "0." + ANSI_RESET + " " + (menuPai == null ? "Sair" : "Voltar Atrás"));
    }

    /**
     * Atribui o menu pai ao menu atual.
     *
     * <p>
     * @param menuPai o menu que será definido como o pai do menu atual.
     * </p>
     */
    private void setMenuPai(Menu menuPai) {
        this.menuPai = menuPai;
    }
}

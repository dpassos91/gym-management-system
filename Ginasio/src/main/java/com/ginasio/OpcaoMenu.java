package com.ginasio;

/**
 * A classe OpcaoMenu representa uma opção dentro de um sistema de menu.
 * Uma opção pode executar uma ação específica, apresentar um submenu ou
 * ser uma descrição simples.
 *
 * <p>
 * Esta classe fornece suporte para três tipos de opções de menu:
 * </p>
 * <ol>
 *   <li>Opções com apenas uma descrição.</li>
 *   <li>Opções que conduzem a um submenu.</li>
 *   <li>Opções que executam uma ação específica quando selecionadas.</li>
 * </ol>
 */
public class OpcaoMenu {
    private final String descricao;
    private Menu submenu;
    private Runnable accao; // Representa o mét0do

    /**
     * Constrói uma instância de OpcaoMenu com uma descrição específica.
     *
     * <p>
     * @param descricao a descrição da opção do menu.
     * </p>
     */
    public OpcaoMenu(String descricao) {
        this.descricao = descricao;
    }

    /**
     * Constrói uma instância de OpcaoMenu com uma descrição específica e um submenu.
     *
     * <p>
     * @param descricao a descrição da opção do menu.
     * </p>
     * <p>
     * @param submenu o submenu associado a esta opção do menu. Se este parâmetro for informado,
     *                selecionar esta opção irá executar o submenu associado.
     * </p>
     */
    public OpcaoMenu(String descricao, Menu submenu) {
        this.descricao = descricao;
        this.submenu = submenu;
    }

    /**
     * Constrói uma instância de OpcaoMenu com uma descrição específica e uma ação a ser executada
     * quando a opção do menu é selecionada.
     *
     * @param descricao a descrição da opção do menu.
     * @param action a ação a ser executada quando a opção do menu é selecionada.
     */
    public OpcaoMenu(String descricao, Runnable action) { // New constructor accepting an action.
        this.descricao = descricao;
        this.accao = action;
    }

    /**
     * Obtém a descrição associada a esta opção de menu.
     *
     * <p>
     * @return a descrição da opção de menu.
     * </p>
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * Executa a funcionalidade associada à opção de menu.
     *
     * <p>
     * A execução ocorre de acordo com as seguintes condições:
     * </p>
     * <ul>
     *   <li>Se houver um submenu associado à opção, o mét0do invoca a execução do submenu.</li>
     *   <li>Caso contrário, se houver uma ação definida, a ação é executada.</li>
     *   <li>Se nenhuma das condições acima for atendida, o mét0do apenas imprime a descrição da opção de menu.</li>
     * </ul>
     */
    public void executar() {
        if (submenu != null) {
            submenu.executar();
        } else if (accao != null) {
            accao.run(); // Executa mét0do
        } else {
            System.out.println("A executar: " + descricao);
        }
    }
}

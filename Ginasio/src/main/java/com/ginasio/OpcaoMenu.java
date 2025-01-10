package com.ginasio;

public class OpcaoMenu {
    private final String descricao;
    private Menu submenu;
    private Runnable accao; // Representa o mét0do

    public OpcaoMenu(String descricao) {
        this.descricao = descricao;
    }

    public OpcaoMenu(String descricao, Menu submenu) {
        this.descricao = descricao;
        this.submenu = submenu;
    }

    public OpcaoMenu(String descricao, Runnable action) { // New constructor accepting an action.
        this.descricao = descricao;
        this.accao = action;
    }

    public String getDescricao() {
        return descricao;
    }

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

package com.ginasio;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menu {
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_RESET = "\u001B[0m";

    private final String titulo;
    private final List<OpcaoMenu> opcoes = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);
    private Menu menuPai;

    public Menu(String titulo) {
        this.titulo = titulo;

    }

    public void adicionarOpcao(String descricao) {
        opcoes.add(new OpcaoMenu(descricao));
    }

    public void adicionarOpcao(String descricao, Runnable accao) {
        opcoes.add(new OpcaoMenu(descricao, accao));
    }

    public void adicionarSubmenu(String descricao, Menu submenu) {
        submenu.setMenuPai(this);
        opcoes.add(new OpcaoMenu(descricao, submenu));
    }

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

    private void exibir() {
        System.out.println(ANSI_RED + "\n=== " + titulo + " ===" + ANSI_RESET);
        for (int i = 0; i < opcoes.size(); i++) {
            System.out.println(ANSI_CYAN + (i + 1) + "." + ANSI_RESET + " " + opcoes.get(i).getDescricao());
        }
        System.out.println(ANSI_CYAN + "0." + ANSI_RESET + " " + (menuPai == null ? "Sair" : "Voltar Atrás"));
    }

    private void setMenuPai(Menu menuPai) {
        this.menuPai = menuPai;
    }
}

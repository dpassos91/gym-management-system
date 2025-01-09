package com.ginasio;

import static com.ginasio.GestaoGinasio.logger;

public class Ginasio {

    private static GestaoGinasio instance;

    public static GestaoGinasio getInstance() {
        if (instance == null) {
            instance = new GestaoGinasio();
        }
        return instance;
    }

    public static void main(String[] args) {
        instance = new GestaoGinasio();

        instance.inicializarSubscricoes();
        instance.inicializarUtilizadores();
        instance.inicializarAulas();

        logger.info("Ginásio aberto");
        instance.exibirLogin();
        //instance.atualizarTudo();
    }
}

// TODO
// REMOVER A PUTA DO RELATORIO DO PROJECTO
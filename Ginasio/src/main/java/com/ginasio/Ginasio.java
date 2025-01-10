package com.ginasio;

import static com.ginasio.GestaoGinasio.logger;

/**
 * A classe Ginasio representa o ponto de entrada principal para a gestão de um sistema de ginásio.
 *
 * <p>
 * Fornece uma instância singleton da classe GestaoGinasio, que atua como o controlador central
 * para inicializar subscrições, utilizadores e aulas dentro da aplicação.
 * </p>
 *
 * <p>
 * A classe Ginasio é responsável por configurar o estado da aplicação e iniciar a interface para o login de utilizadores.
 * </p>
 */
public class Ginasio {

    private static GestaoGinasio instance;

    /**
     * Fornece uma instância singleton da classe GestaoGinasio.
     *
     * <p>
     * Garante que apenas uma instância de GestaoGinasio é criada e partilhada durante t0do o ciclo de vida da aplicação.
     * </p>
     *
     * <p>
     *
     * @return A instância singleton da classe GestaoGinasio.
     * </p>
     */
    public static GestaoGinasio getInstance() {
        if (instance == null) {
            instance = new GestaoGinasio();
        }
        return instance;
    }

    /**
     * O mét0do principal que serve como ponto de entrada da aplicação.
     *
     * <p>
     * Este mét0do inicializa uma instância da classe GestaoGinasio, configura o estado inicial da aplicação,
     * como subscrições, utilizadores e aulas, e abre a interface para o login dos utilizadores.
     * </p>
     *
     * <p>
     *
     * @param args Os argumentos da linha de comandos (não utilizados no mét0do).
     *             </p>
     */
    public static void main(String[] args) {
        instance = new GestaoGinasio();


        instance.inicializarSubscricoes();
        instance.inicializarUtilizadores();
        instance.inicializarAulas();

        logger.info("Ginásio aberto");
        instance.exibirLogin();

    }
}

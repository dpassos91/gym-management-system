package com.ginasio;

/**
 * Classe que representa uma subscrição do tipo SubRegular, derivada da classe Subscricao.
 *
 * <p>
 * A SubRegular é uma subscrição configurada para oferecer opções específicas
 * de custo e limite de aulas. Utiliza valores pré-definidos para simplificar a criação
 * de instâncias do tipo "Regular".
 * </p>
 */
public class SubRegular extends Subscricao {

    /**
     * Constrói uma instância da subscrição SubRegular.
     *
     * <p>
     * A subscrição SubRegular é inicializada com valores pré-definidos:
     * "Regular" como o nome da subscrição, 59,90 como o custo mensal
     * e um limite de 2 aulas.
     * </p>
     */
    public SubRegular() {
        super("Regular", 59.90, 2);
    }
}
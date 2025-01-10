package com.ginasio;

/**
 * Representa uma subscrição específica chamada "Livre Trânsito".
 *
 * <p>
 * Esta subscrição é caracterizada pelo seguinte:
 * </p>
 * <ul>
 * <li>Nome: "Livre Trânsito"</li>
 * <li>Custo mensal: 69.00</li>
 * <li>Limite de aulas: Ilimitado (representado pelo valor -1)</li>
 * </ul>
 *
 * <p>
 * A classe herda de Subscricao, utilizando o construt0r da classe base
 * para configurar os valores correspondentes.
 * </p>
 */
public class SubLivreTransito extends Subscricao {

    /**
     * Construtor da classe SubLivreTransito.
     *
     * <p>
     * Inicializa uma nova instância da subscrição "Livre Trânsito" com os seguintes valores:
     * </p>
     * <ul>
     * <li>Nome: "Livre Trânsito"</li>
     * <li>Custo mensal: 69.00</li>
     * <li>Limite de aulas: ilimitado (representado por -1)</li>
     * </ul>
     *
     * <p>
     * A configuração é realizada através da chamada ao construt0r da classe base Subscricao.
     * </p>
     */
    public SubLivreTransito () {
        super("Livre Trânsito", 69.00, -1);
    }
}

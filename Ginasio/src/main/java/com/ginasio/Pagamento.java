package com.ginasio;

import lombok.Setter;

import java.time.LocalDate;

/**
 * Classe que representa um pagamento.
 *
 * <p>
 * Contém informações como a data do pagamento, o valor e a sua situação de validação.
 * </p>
 */
public class Pagamento {
    private LocalDate dataPagamento;
    private double valor;
    // Setter para pagamento valido
    @Setter
    private boolean valido;

    /**
     * Construtor da classe Pagamento.
     *
     * <p>
     * @param dataPagamento A data em que o pagamento foi realizado.
     * </p>
     *
     * <p>
     * @param valor O valor do pagamento.
     * </p>
     */
    public Pagamento(LocalDate dataPagamento, double valor) {
        this.dataPagamento = dataPagamento;
        this.valor = valor;
        this.valido = false;
    }

    /**
     * Marca o pagamento como validado.
     *
     * <p>
     * Altera o estado interno do atributo que indica se o pagamento é válido.
     * </p>
     */
    // Mét0do que marca o pagamento como validado
    public void validar() {
        this.valido = true;
    }

    /**
     * Retorna a data associada ao pagamento.
     *
     * <p>
     * @return A data do pagamento como um objeto LocalDate.
     * </p>
     */
    // Mét0do que retorna a data de pagamento
    public LocalDate getDataPagamento() {
        return dataPagamento;
    }

    /**
     * Retorna o valor associado ao pagamento.
     *
     * <p>
     * @return O valor do pagamento como um número de ponto flutuante.
     * </p>
     */
    // Mét0do que retorna o valor do pagamento
    public double getValor() {
        return valor;
    }

    /**
     * Retorna o estado de validade do pagamento.
     *
     * <p>
     * @return true se o pagamento for válido; false caso contrário.
     * </p>
     */
    // Mét0do que retorna o pagamento como válido
    public boolean isValido() {
        return valido;
    }

    /**
     * Retorna uma representação em string do objeto Pagamento, incluindo a data
     * do pagamento e o seu valor.
     *
     * <p>
     * @return Uma string contendo a data do pagamento e o valor no formato:
     *         "Data de Pagamento -> {data} | Valor: {valor}".
     * </p>
     */
    // Mét0do que converte o objeto Pagamento numa representação textual
    @Override
    public String toString() {
        return String.format("Data de Pagamento -> %s | Valor: %s",
                this.getDataPagamento(),
                this.getValor());
    }
}


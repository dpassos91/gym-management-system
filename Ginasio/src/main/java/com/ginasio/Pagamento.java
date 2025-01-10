package com.ginasio;

//TODO
// JSON?
// Lombok

import lombok.Setter;

import java.time.LocalDate;

public class Pagamento {
    private LocalDate dataPagamento;
    private double valor;
    // Setter para pagamento valido
    @Setter
    private boolean valido;

    public Pagamento(LocalDate dataPagamento, double valor) {
        this.dataPagamento = dataPagamento;
        this.valor = valor;
        this.valido = false;
    }

    // Mét0do que marca o pagamento como validado
    public void validar() {
        this.valido = true;
    }

    // Mét0do que retorna a data de pagamento
    public LocalDate getDataPagamento() {
        return dataPagamento;
    }

    // Mét0do que retorna o valor do pagamento
    public double getValor() {
        return valor;
    }

    // Mét0do que retorna o pagamento como válido
    public boolean isValido() {
        return valido;
    }

    // Mét0do que converte o objeto Pagamento numa representação textual
    @Override
    public String toString() {
        return String.format("Data de Pagamento -> %s | Valor: %s",
                this.getDataPagamento(),
                this.getValor());
    }
}


package com.ginasio;

//TODO
// Lombok

import java.time.LocalDate;

public class Pagamento {
    private LocalDate dataPagamento;
    private double valor;
    private boolean valido;

    public Pagamento(LocalDate dataPagamento, double valor) {
        this.dataPagamento = dataPagamento;
        this.valor = valor;
        this.valido = false; // Inicialmente não validado
    }

    public void validar() {
        this.valido = true; // Marca o pagamento como validado
    }

    public LocalDate getDataPagamento() {
        return dataPagamento;
    }

    public double getValor() {
        return valor;
    }

    public boolean isValido() {
        return valido;
    }

    @Override
    public String toString() {
        return "Pagamento{" +
                "dataPagamento=" + dataPagamento +
                ", valor=" + valor +
                ", valido=" + valido +
                '}';
    }
}


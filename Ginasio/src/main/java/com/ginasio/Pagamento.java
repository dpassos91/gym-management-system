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
        this.valido = false;
    }

    // Mét0do para validar o pagamento
    public void validarPagamento() {
        this.valido = true;
    }

    public LocalDate getDataPagamento() {
        return dataPagamento;
    }

    public double getValor() {
        return valor;
    }

    public boolean valido() {
        return valido;
    }
}


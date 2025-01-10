package com.ginasio;

//TODO
// JSON?

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

import static com.ginasio.Horario.formatarDiaSemana;

public class Pagamento {
    private LocalDate dataPagamento;
    private double valor;
    private boolean valido;

    public Pagamento(LocalDate dataPagamento, double valor) {
        this.dataPagamento = dataPagamento;
        this.valor = valor;
        this.valido = false; // Inicialmente não validado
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

    //TODO
    // Rever formatação
    // Mét0do que converte o objeto Pagamento numa representação textual
    @Override
    public String toString() {
        return String.format("Data de Pagamento -> %s | Valor: %s",
                this.getDataPagamento(),
                this.getValor());
    }
}


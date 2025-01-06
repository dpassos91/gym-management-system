package com.ginasio;

//TODO
// Esta subclasse está a funcionar como é suposto?
// Rever subclasses em geral

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class SubOffPeak extends Subscricao {

    private boolean estaHorarioPonta;
    private LocalTime horarioPontaInicio = LocalTime.of(17, 0);
    private LocalTime horarioPontaFim = LocalTime.of(20, 0);
    private LocalTime horarioTeste = LocalTime.now().truncatedTo(ChronoUnit.SECONDS);

    public SubOffPeak() {
        super("Off-Peak", 49.00, 0);
        this.estaHorarioPonta = estaHorarioPonta;
    }


    public boolean isEstaHorarioPonta() {
        return estaHorarioPonta;
    }
}
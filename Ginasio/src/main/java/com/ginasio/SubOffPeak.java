package com.ginasio;

//TODO
// Esta subclasse está a funcionar como é suposto?
// Rever subclasses em geral

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
//○ Só permite que o aluno se inscreva a aulas fora da hora de ponta (17-20h)
//○ Não existe limite ao número de aulas para inscrição caso as aulas sejam realizadas fora da hora de ponta
//○ Custo de 49€ / mês

public class SubOffPeak extends Subscricao {

    private boolean estaHorarioPonta;
    private LocalTime horarioPontaInicio = LocalTime.of(17, 0);
    private LocalTime horarioPontaFim = LocalTime.of(20, 0);
    private LocalTime horarioTeste = LocalTime.now().truncatedTo(ChronoUnit.SECONDS);

    public SubOffPeak() {
        super("Off-Peak", 49.00, 0);
        this.estaHorarioPonta = estaHorarioPonta;
    }

    public boolean verificaHorarioPonta() {
        estaHorarioPonta = !horarioTeste.isBefore(horarioPontaInicio) && !horarioTeste.isAfter(horarioPontaFim);
        System.out.println("São neste momento " + horarioTeste + ". " + (estaHorarioPonta ? " Está" : "Não está") + " em horário de ponta.");
        return estaHorarioPonta;
    }

    public boolean isEstaHorarioPonta() {
        return estaHorarioPonta;
    }
}
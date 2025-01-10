package com.ginasio;

import lombok.Getter;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

/**
 * A classe SubOffPeak representa um tipo específico de subscrição
 * chamado "Off-Peak", com características distintas de horários de utilização.
 *
 * <p>
 * Este tipo de subscrição tem um custo fixo mensal e limita a utilização
 * durante horários classificados como horários de ponta.
 * </p>
 */
public class SubOffPeak extends Subscricao {

    /**
     * -- GETTER --
     *  Verifica se o horário atual está classificado como horário de ponta.
     *
     * @return true se o horário atual estiver dentro do período designado como horário de ponta, caso contrário false.
     */
    @Getter
    private boolean estaHorarioPonta;
    private LocalTime horarioPontaInicio = LocalTime.of(17, 0);
    private LocalTime horarioPontaFim = LocalTime.of(20, 0);
    private LocalTime horarioTeste = LocalTime.now().truncatedTo(ChronoUnit.SECONDS);

    /**
     * Construtor padrão para a classe SubOffPeak.
     *
     * <p>
     * Este construtor inicializa uma instância da classe SubOffPeak, definindo
     * os valores padrão para a subscrição Off-Peak. Especificamente, chama
     * o construt0r da classe pai Subscricao, atribuindo o nome "Off-Peak",
     * um custo mensal fixo de 49.00 e um limite de aulas de 0.
     * </p>
     */
    public SubOffPeak() {
        super("Off-Peak", 49.00, 0);
        this.estaHorarioPonta = estaHorarioPonta;
    }


}
package com.ginasio;

import lombok.Getter;
import lombok.Setter;
import org.json.JSONObject;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A classe Horario representa um horário com detalhes sobre o dia da semana,
 * hora de início, hora de fim, data de início e data de fim.
 *
 * <p>
 * Fornece funcionalidades para determinar conflitos com outros horários,
 * formatar nomes de dias e converter para um objeto JSON.
 * </p>
 */
public class Horario {
    // Getter e Setter para DayOfWeek
    @Getter
    @Setter
    private DayOfWeek diaSemana;
    // Getter e Setter para LocalTime
    @Getter
    @Setter
    private LocalTime horaInicio;
    // Getter e Setter para LocalTime
    @Getter
    @Setter
    private LocalTime horaFim;
    // Getter e Setter para LocalDate
    @Getter
    @Setter
    private LocalDate dataInicio;
    // Getter e Setter para LocalDate
    @Getter
    @Setter
    private LocalDate dataFim;

    //TODO
    // Porque temos dois construtores?

    /**
     * Constrói um objeto Horario com o dia da semana, hora de início, hora de fim,
     * data de início e data de fim especificados.
     *
     * <p>
     * @param diaSemana o dia da semana associado a este horário
     * </p>
     *
     * <p>
     * @param horaInicio a hora de início do horário
     * </p>
     *
     * <p>
     * @param horaFim a hora de fim do horário
     * </p>
     *
     * <p>
     * @param dataInicio a data de início do horário
     * </p>
     *
     * <p>
     * @param dataFim a data de fim do horário
     * </p>
     */
    public Horario(DayOfWeek diaSemana, LocalTime horaInicio, LocalTime horaFim, LocalDate dataInicio, LocalDate dataFim) {
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFim = horaFim;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
    }

    /**
     * Constrói um objeto Horario com base nas informações contidas num JSONObject.
     *
     * <p>
     * @param jsonObject o objeto JSONObject contendo as informações utilizadas para inicializar os campos
     * do objeto Horario. O JSONObject deve conter as chaves:
     * </p>
     *
     * <p>
     * - "inicio" (hora de início no formato HH:mm),
     * </p>
     *
     * <p>
     * - "fim" (hora de fim no formato HH:mm),
     * </p>
     *
     * <p>
     * - "dataInicio" (data de início no formato yyyy-MM-dd),
     * </p>
     *
     * <p>
     * - "dataFim" (data de fim no formato yyyy-MM-dd),
     * </p>
     *
     * <p>
     * - "dia" (representação textual do dia da semana compatível com os valores de DayOfWeek).
     * </p>
     */
    public Horario(JSONObject jsonObject) {
        String inicio = jsonObject.getString("inicio");
        String fim = jsonObject.getString("fim");
        String dataInicio = jsonObject.getString("dataInicio");
        String dataFim = jsonObject.getString("dataFim");

        this.diaSemana = DayOfWeek.valueOf(jsonObject.getString("dia"));
        this.horaInicio = LocalTime.of(Integer.parseInt(inicio.substring(0, 2)), Integer.parseInt(inicio.substring(3, 5)));
        this.horaFim = this.horaInicio.plusHours(1);
        this.dataInicio = LocalDate.of(Integer.parseInt(dataInicio.substring(0, 4)), Integer.parseInt(dataInicio.substring(5, 7)), Integer.parseInt(dataInicio.substring(8, 10)));
        this.dataFim = LocalDate.of(Integer.parseInt(dataFim.substring(0, 4)), Integer.parseInt(dataFim.substring(5, 7)), Integer.parseInt(dataFim.substring(8, 10)));
    }

    /**
     * Converte o objeto Horario atual numa representação JSONObject.
     *
     * <p>
     * O JSONObject resultante contém as seguintes chaves e valores:
     * </p>
     *
     * <p>
     * - "dia": A representação textual do dia da semana.
     * </p>
     *
     * <p>
     * - "inicio": A hora de início do horário.
     * </p>
     *
     * <p>
     * - "fim": A hora de fim do horário.
     * </p>
     *
     * <p>
     * - "dataInicio": A data de início do horário.
     * </p>
     *
     * <p>
     * - "dataFim": A data de fim do horário.
     * </p>
     *
     * <p>
     * @return um JSONObject que representa este objeto Horario com os seus detalhes.
     * </p>
     */
    public JSONObject toJSONObject() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("dia", this.getDiaSemana().toString());
        map.put("inicio", this.getHoraInicio());
        map.put("fim", this.getHoraFim());
        map.put("dataInicio", this.getDataInicio());
        map.put("dataFim", this.getDataFim());
        return new JSONObject(map);
    }

    /**
     * Formata o dia da semana para que a primeira letra de cada palavra esteja em maiúscula,
     * mantendo a separação por hífen, se aplicável (por exemplo, "Segunda-Feira").
     *
     * <p>
     * @param dia o dia da semana a ser formatado, na sua representação textual original
     * </p>
     *
     * <p>
     * @return o dia da semana com a primeira letra de cada palavra em maiúscula e o restante em minúscula
     * </p>
     */
    // Mét0do para formatar o dia da semana com upper case nas duas palavras ("Segunda-Feira", ...)
    public static String formatarDiaSemana(String dia) {
        String[] palavras = dia.split("-"); // Divide o nome em palavras, assumindo que podem usar hífen no futuro
        StringBuilder diaFormatado = new StringBuilder();
        for (String palavra : palavras) {
            if (!diaFormatado.isEmpty()) {
                diaFormatado.append("-"); // Adiciona hífen entre as palavras, se necessário
            }
            // Capitaliza a primeira letra de cada palavra
            diaFormatado.append(Character.toUpperCase(palavra.charAt(0))).append(palavra.substring(1).toLowerCase());
        }
        return diaFormatado.toString();
    }

    /**
     * Verifica se existe conflito entre o horário atual e outro horário fornecido.
     *
     * <p>
     * Dois horários são considerados conflitantes se partilham o mesmo dia da semana
     * e possuem sobreposição de horas. Ou seja, o horário de término de um não ocorre antes
     * do horário de início do outro, e vice-versa.
     * </p>
     *
     * <p>
     * @param outro o outro objeto Horario que deve ser comparado para verificar conflitos
     * </p>
     *
     * <p>
     * @return true se os dois horários forem conflitantes, false caso contrário
     * </p>
     */
    // Mét0do para aferir se os horários são compatíveis
    public boolean conflitoHorarios(Horario outro) {
        if (this.diaSemana != outro.diaSemana) return false;
        return !this.horaFim.isBefore(outro.horaInicio) && !this.horaInicio.isAfter(outro.horaFim);
    }

    /**
     * Retorna a representação em formato de texto do objeto Horario, incluindo o dia da
     * semana, hora de início, hora de fim, data de início e data de fim.
     *
     * <p>
     * @return uma representação em formato de texto do objeto Horario com os seus detalhes.
     * </p>
     */
    // Mét0do que devolve a representação em string do horário, incluindo dia da semana, horas e datas de início e fim
    @Override
    public String toString() {
        return "Horario{" +
                "diaSemana=" + diaSemana +
                ", horaInicio=" + horaInicio +
                ", horaFim=" + horaFim +
                ", dataInicio=" + dataInicio +
                ", dataFim=" + dataFim +
                '}';
    }
}

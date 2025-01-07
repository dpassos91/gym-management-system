package com.ginasio;

import lombok.Getter;
import lombok.Setter;
import org.json.JSONObject;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.LinkedHashMap;
import java.util.Map;

//TODO
// Lombok para getters e setters?

public class Horario {
    // LEGENDA
    @Getter
    @Setter
    private DayOfWeek diaSemana;
    // LGENDA
    @Getter
    @Setter
    private LocalTime horaInicio;
    // LEGENDA
    @Getter
    @Setter
    private LocalTime horaFim;
    // LEGENDA
    @Getter
    @Setter
    private LocalDate dataInicio;
    // LEGENDA
    @Getter
    @Setter
    private LocalDate dataFim;

    //TODO
    // Porque temos dois construtores?

    public Horario(DayOfWeek diaSemana, LocalTime horaInicio, LocalTime horaFim, LocalDate dataInicio, LocalDate dataFim) {
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFim = horaFim;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
    }

    public Horario(JSONObject jsonObject) {
        String inicio = jsonObject.getString("inicio");
        String fim = jsonObject.getString("fim");
        String dataInicio = jsonObject.getString("dataInicio");
        String dataFim = jsonObject.getString("dataFim");

        this.diaSemana = DayOfWeek.valueOf(jsonObject.getString("dia"));
        this.horaInicio = LocalTime.of(Integer.parseInt(inicio.substring(0, 2)), Integer.parseInt(inicio.substring(3, 5)));
        this.horaFim = LocalTime.of(Integer.parseInt(fim.substring(0, 2)), Integer.parseInt(fim.substring(3, 5)));
        this.dataInicio = LocalDate.of(Integer.parseInt(dataInicio.substring(0, 4)), Integer.parseInt(dataInicio.substring(5, 7)), Integer.parseInt(dataInicio.substring(8, 10)));
        this.dataFim = LocalDate.of(Integer.parseInt(dataFim.substring(0, 4)), Integer.parseInt(dataFim.substring(5, 7)), Integer.parseInt(dataFim.substring(8, 10)));
    }

    public JSONObject toJSONObject() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("dia", this.getDiaSemana().toString());
        map.put("inicio", this.getHoraInicio());
        map.put("fim", this.getHoraFim());
        map.put("dataInicio", this.getDataInicio());
        map.put("dataFim", this.getDataFim());
        return new JSONObject(map);
    }

    /*public DayOfWeek getDiaSemana() {
        return diaSemana;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public LocalTime getHoraFim() {
        return horaFim;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDiaSemana(DayOfWeek diaSemana) {
        this.diaSemana = diaSemana;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public void setHoraFim(LocalTime horaFim) {
        this.horaFim = horaFim;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }*/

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

    // Mét0do para aferir se os horários são compatíveis
    public boolean conflitoHorarios(Horario outro) {
        if (this.diaSemana != outro.diaSemana) return false;
        return !this.horaFim.isBefore(outro.horaInicio) && !this.horaInicio.isAfter(outro.horaFim);
    }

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

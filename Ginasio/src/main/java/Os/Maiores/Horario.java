package Os.Maiores;

import org.json.JSONObject;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;

public class Horario {
    private DayOfWeek diaSemana;
    private LocalTime horaInicio;
    private LocalTime horaFim;
    private LocalDate dataInicio;
    private LocalDate dataFim;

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

    public DayOfWeek getDiaSemana() {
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
    }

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

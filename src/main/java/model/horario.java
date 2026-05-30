package model;

import java.sql.Time;

public class horario {
    private int idHorario;
    private int idRecurso;
    private String diaSemana;
    private java.sql.Time horaInicio;
    private java.sql.Time horaFin;


    public horario(int idHorario, int idRecurso, String diaSemana, java.sql.Time horaInicio, java.sql.Time horaFin) {
        this.idHorario = idHorario;
        this.idRecurso = idRecurso;
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }
    public int getId() { return idHorario; }
    public int getIdRecurso() { return idRecurso; }
    public String getDiaSemana() { return diaSemana; }
    public Time getHoraInicio() { return horaInicio; }
    public Time getHoraFin() { return horaFin; }


    @Override
    public String toString() {
        return "Horario [ID: " + idHorario +
                " | Recurso: " + idRecurso +
                " | Día: " + diaSemana +
                " | De: " + horaInicio +
                " a: " + horaFin + "]";
    }
}
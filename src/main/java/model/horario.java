package model;

import java.sql.Time;

public class horario {
    private int id;
    private int idRecurso;
    private String diaSemana;
    private Time horaInicio;
    private Time horaFin;

    public horario(int id, int idRecurso, String diaSemana, Time horaInicio, Time horaFin) {
        this.id = id;
        this.idRecurso = idRecurso;
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    // Getters
    public int getId() { return id; }
    public int getIdRecurso() { return idRecurso; }
    public String getDiaSemana() { return diaSemana; }
    public Time getHoraInicio() { return horaInicio; }
    public Time getHoraFin() { return horaFin; }
}
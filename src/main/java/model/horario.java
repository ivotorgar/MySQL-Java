package model;

public class horario {
    private int id;
    private int idRecurso;
    private String diaSemana;
    private java.sql.Time horaInicio;
    private java.sql.Time horaFin;

    public horario(int id, int idRecurso, String diaSemana, java.sql.Time horaInicio, java.sql.Time horaFin) {
        this.id = id;
        this.idRecurso = idRecurso;
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    public int getId() { return id; }
    public int getIdRecurso() { return idRecurso; }
    public String getDiaSemana() { return diaSemana; }
    public java.sql.Time getHoraInicio() { return horaInicio; }
    public java.sql.Time getHoraFin() { return horaFin; }
}
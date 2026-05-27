package model;

public class DisponibleEn {
    private int idRecurso;
    private int idHorario;

    public DisponibleEn() {
    }

    public DisponibleEn(int idRecurso, int idHorario) {
        this.idRecurso = idRecurso;
        this.idHorario = idHorario;
    }

    // Getters y Setters
    public int getIdRecurso() { return idRecurso; }
    public void setIdRecurso(int idRecurso) { this.idRecurso = idRecurso; }

    public int getIdHorario() { return idHorario; }
    public void setIdHorario(int idHorario) { this.idHorario = idHorario; }

    @Override
    public String toString() {
        return "DisponibleEn{" + "idRecurso=" + idRecurso + ", idHorario=" + idHorario + '}';
    }
}
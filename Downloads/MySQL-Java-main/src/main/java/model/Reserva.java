package model;

import java.time.LocalDate;
import java.sql.Time;
import java.math.BigDecimal;

public class Reserva {
    private int idRecurso;
    private int idReservaLocal;
    private int idUsuario;
    private LocalDate fecha;
    private Time horaInicio;
    private Time horaFin;
    private BigDecimal coste;
    private int numeroPlazas;
    private String motivo;
    private String observaciones;

    // Constructor completo
    public Reserva(int idRecurso, int idReservaLocal, int idUsuario, LocalDate fecha,
                   Time horaInicio, Time horaFin, BigDecimal coste, int numeroPlazas,
                   String motivo, String observaciones) {
        this.idRecurso = idRecurso;
        this.idReservaLocal = idReservaLocal;
        this.idUsuario = idUsuario;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.coste = coste;
        this.numeroPlazas = numeroPlazas;
        this.motivo = motivo;
        this.observaciones = observaciones;
    }

    // Getters y Setters
    public int getIdRecurso() { return idRecurso; }
    public void setIdRecurso(int idRecurso) { this.idRecurso = idRecurso; }

    public int getIdReservaLocal() { return idReservaLocal; }
    public void setIdReservaLocal(int idReservaLocal) { this.idReservaLocal = idReservaLocal; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public Time getHoraInicio() { return horaInicio; }
    public void setHoraInicio(Time horaInicio) { this.horaInicio = horaInicio; }

    public Time getHoraFin() { return horaFin; }
    public void setHoraFin(Time horaFin) { this.horaFin = horaFin; }

    public BigDecimal getCoste() { return coste; }
    public void setCoste(BigDecimal coste) { this.coste = coste; }

    public int getNumeroPlazas() { return numeroPlazas; }
    public void setNumeroPlazas(int numeroPlazas) { this.numeroPlazas = numeroPlazas; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    @Override
    public String toString() {
        return "Reserva #" + idReservaLocal +
                " | Fecha: " + fecha +
                " | Horario: " + horaInicio + " a " + horaFin +
                " | Plazas: " + numeroPlazas +
                " | Motivo: " + motivo;
    }
}
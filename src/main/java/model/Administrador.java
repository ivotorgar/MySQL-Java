package model;

import java.time.LocalDate;

public class Administrador extends Usuario {
    private String telefonoGuardia;

    public Administrador(String correo, String contrasena, String nombre, LocalDate fecha, String telefonoGuardia) {
        super(correo, contrasena, nombre, fecha, "Administrador");
        this.telefonoGuardia = telefonoGuardia;
    }

    public String getTelefonoGuardia() {
        return telefonoGuardia;
    }

    @Override
    public String toString() {
        return super.toString() + " [Teléfono de Guardia: " + telefonoGuardia + "]";
    }
}
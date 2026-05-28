package model;

import java.time.LocalDate;

public class Usuario {
    private String correo;
    private String contrasena;
    private String nombre;
    private LocalDate fechaNacimiento;
    private String tipo;

    public Usuario(String correo, String contrasena, String nombre, LocalDate fechaNacimiento, String tipo) {
        this.correo = correo;
        this.contrasena = contrasena;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.tipo = tipo;
    }

    // Getters
    public String getCorreo() { return correo; }
    public String getPass() { return contrasena; }
    public String getNombre() { return nombre; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }

    public String getTipoUsuario() {
        return tipo;
    }

    public String getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return "Usuario [" +
                "Nombre: " + nombre +
                " | Correo: " + correo +
                " | Tipo: " + tipo +
                "]";
    }
}
package model;

import java.time.LocalDate;

public class UsuarioNormal extends Usuario {
    private String direccion;
    private String telefonoMovil;
    private String fotografia;

    public UsuarioNormal(String correo, String contrasena, String nombre, LocalDate fecha, String direccion, String telefonoMovil, String fotografia) {
        super(correo, contrasena, nombre, fecha, "Normal");
        this.direccion = direccion;
        this.telefonoMovil = telefonoMovil;
        this.fotografia = fotografia;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTelefonoMovil() {
        return telefonoMovil;
    }

    public String getFotografia() {
        return fotografia;
    }
}
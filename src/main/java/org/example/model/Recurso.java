package org.example.model;

public class Recurso {
    private int id;
    private String nombre;
    private String descripcion; // <--- Fíjate que termina en 'on'

    public Recurso(int id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; } // <--- Este es el que usa el org.example.controller.Main
}
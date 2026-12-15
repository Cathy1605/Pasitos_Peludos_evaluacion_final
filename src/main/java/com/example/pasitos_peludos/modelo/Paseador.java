package com.example.pasitos_peludos.modelo;

public class Paseador {

    // Atributos
    private int idPaseador;
    private String nombre;
    private String telefono;
    private String correo;
    private boolean disponible = true;

    // Constructor vacío
    public Paseador() {
    }

    // Constructor con parámetros
    public Paseador(int idPaseador, String nombre,
                    String telefono, String correo,
                    boolean disponible) {

        this.idPaseador = idPaseador;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.disponible = disponible;
    }

    // Getters y Setters

    public int getIdPaseador() {
        return idPaseador;
    }

    public void setIdPaseador(int idPaseador) {
        this.idPaseador = idPaseador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
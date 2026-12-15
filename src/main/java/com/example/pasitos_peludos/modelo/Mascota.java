
package com.example.pasitos_peludos.modelo;

public class Mascota {

    // Atributos
    private int idMascota;
    private int idCliente;
    private String nombre;
    private String raza;
    private int edad;
    private String tamano;

    // Constructor vacío
    public Mascota() {
    }

    // Constructor con parámetros
    public Mascota(int idMascota, int idCliente,
                   String nombre, String raza,
                   int edad, String tamano) {

        this.idMascota = idMascota;
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.raza = raza;
        this.edad = edad;
        this.tamano = tamano;
    }

    // Getters y Setters

    public int getIdMascota() {
        return idMascota;
    }

    public void setIdMascota(int idMascota) {
        this.idMascota = idMascota;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    @Override
    public String toString() {
        return nombre;
    }
}

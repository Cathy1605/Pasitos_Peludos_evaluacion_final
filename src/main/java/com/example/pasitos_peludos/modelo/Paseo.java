package com.example.pasitos_peludos.modelo;

import java.time.LocalDateTime;
import java.math.BigDecimal;

public class Paseo {

    // Atributos
    private int idPaseo;
    private int idMascota;
    private int idPaseador;
    private LocalDateTime fechaHora;
    private int duracion;
    private String tipoPaseo = "Individual";
    private boolean descuento = false;
    private BigDecimal precio;
    private String estado = "Pendiente";

    // Constructor vacío
    public Paseo() {
    }

    // Constructor original
    public Paseo(int idPaseo, int idMascota,
                 int idPaseador, LocalDateTime fechaHora,
                 int duracion, BigDecimal precio,
                 String estado) {

        this.idPaseo = idPaseo;
        this.idMascota = idMascota;
        this.idPaseador = idPaseador;
        this.fechaHora = fechaHora;
        this.duracion = duracion;
        this.precio = precio;
        this.estado = estado;
    }

    // Constructor completo
    public Paseo(int idPaseo, int idMascota,
                 int idPaseador, LocalDateTime fechaHora,
                 int duracion, String tipoPaseo,
                 boolean descuento, BigDecimal precio,
                 String estado) {

        this.idPaseo = idPaseo;
        this.idMascota = idMascota;
        this.idPaseador = idPaseador;
        this.fechaHora = fechaHora;
        this.duracion = duracion;
        this.tipoPaseo = tipoPaseo;
        this.descuento = descuento;
        this.precio = precio;
        this.estado = estado;
    }

    // Getters y Setters

    public int getIdPaseo() {
        return idPaseo;
    }

    public void setIdPaseo(int idPaseo) {
        this.idPaseo = idPaseo;
    }

    public int getIdMascota() {
        return idMascota;
    }

    public void setIdMascota(int idMascota) {
        this.idMascota = idMascota;
    }

    public int getIdPaseador() {
        return idPaseador;
    }

    public void setIdPaseador(int idPaseador) {
        this.idPaseador = idPaseador;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getTipoPaseo() {
        return tipoPaseo;
    }

    public void setTipoPaseo(String tipoPaseo) {
        this.tipoPaseo = tipoPaseo;
    }

    public boolean isDescuento() {
        return descuento;
    }

    public void setDescuento(boolean descuento) {
        this.descuento = descuento;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Paseo " + idPaseo + " - " + estado;
    }
}
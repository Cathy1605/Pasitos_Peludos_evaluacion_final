package com.example.pasitos_peludos.modelo;

import java.math.BigDecimal;

public abstract class ServicioPaseo {

    private int duracion;

    public ServicioPaseo(int duracion) {
        this.duracion = duracion;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public abstract BigDecimal calcularPrecio();
}
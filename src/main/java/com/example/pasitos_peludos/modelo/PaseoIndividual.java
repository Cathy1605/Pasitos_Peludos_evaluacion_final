package com.example.pasitos_peludos.modelo;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PaseoIndividual extends ServicioPaseo {

    public PaseoIndividual(int duracion) {
        super(duracion);
    }

    @Override
    public BigDecimal calcularPrecio() {

        return BigDecimal.valueOf(8000)
                .multiply(BigDecimal.valueOf(getDuracion()))
                .divide(BigDecimal.valueOf(60),
                        2, RoundingMode.HALF_UP);
    }
}
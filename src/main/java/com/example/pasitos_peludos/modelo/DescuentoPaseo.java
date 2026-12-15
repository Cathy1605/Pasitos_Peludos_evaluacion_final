package com.example.pasitos_peludos.modelo;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DescuentoPaseo implements Descontable {

    @Override
    public BigDecimal aplicarDescuento(BigDecimal precio) {

        return precio.multiply(new BigDecimal("0.90"))
                .setScale(2, RoundingMode.HALF_UP);
    }
}
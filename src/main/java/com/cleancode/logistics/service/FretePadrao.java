package com.cleancode.logistics.service;

import com.cleancode.logistics.model.Entrega;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class FretePadrao implements CalculadoraFrete {
    private static final BigDecimal FATOR_MULTIPLICADOR = new BigDecimal("1.2");

    @Override
    public BigDecimal calcular(Entrega entrega) {
        BigDecimal peso = BigDecimal.valueOf(entrega.getPeso());
        return peso.multiply(FATOR_MULTIPLICADOR)
                .setScale(2, RoundingMode.HALF_UP);
    }
}

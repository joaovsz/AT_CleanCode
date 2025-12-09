package com.cleancode.logistics.service;

import com.cleancode.logistics.model.Entrega;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class FreteExpresso implements CalculadoraFrete {
    private static final BigDecimal FATOR_MULTIPLICADOR = new BigDecimal("1.5");
    private static final BigDecimal TAXA_EXTRA = new BigDecimal("10.0");

    @Override
    public BigDecimal calcular(Entrega entrega) {
        BigDecimal peso = BigDecimal.valueOf(entrega.getPeso());
        return peso.multiply(FATOR_MULTIPLICADOR)
                .add(TAXA_EXTRA)
                .setScale(2, RoundingMode.HALF_UP);
    }
}

package com.cleancode.logistics.service;

import com.cleancode.logistics.model.Entrega;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class FreteEconomico implements CalculadoraFrete {
    private static final BigDecimal FATOR_MULTIPLICADOR = new BigDecimal("1.1");
    private static final BigDecimal DESCONTO = new BigDecimal("5.0");

    @Override
    public BigDecimal calcular(Entrega entrega) {
        BigDecimal peso = BigDecimal.valueOf(entrega.getPeso());
        BigDecimal custo = peso.multiply(FATOR_MULTIPLICADOR).subtract(DESCONTO);

        // Garante que o frete não seja negativo
        if (custo.compareTo(BigDecimal.ZERO) < 0) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }

        return custo.setScale(2, RoundingMode.HALF_UP);
    }
}

package com.cleancode.logistics.service;

import com.cleancode.logistics.model.Entrega;
import java.math.BigDecimal;

public interface CalculadoraFrete {
    BigDecimal calcular(Entrega entrega);
}

package com.cleancode.logistics.service;

import com.cleancode.logistics.model.Entrega;
import com.cleancode.logistics.model.TipoFrete;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.Map;

/**
 * Implementação do padrão Strategy/Dispatcher.
 * Seleciona a estratégia correta de cálculo com base no tipo de frete da
 * entrega.
 * Permite adicionar novas estratégias sem alterar a lógica de consumo
 * (EtiquetaService).
 */
public class SeletorCalculadoraFrete implements CalculadoraFrete {
    private final Map<TipoFrete, CalculadoraFrete> estrategias;

    public SeletorCalculadoraFrete() {
        this.estrategias = new EnumMap<>(TipoFrete.class);
        // Inicialização padrão das estratégias conhecidas
        // Em um ambiente Spring/CDI, isso poderia ser injetado automaticamente
        this.estrategias.put(TipoFrete.EXPRESSO, new FreteExpresso());
        this.estrategias.put(TipoFrete.PADRAO, new FretePadrao());
        this.estrategias.put(TipoFrete.ECONOMICO, new FreteEconomico());
    }

    public void registrarEstrategia(TipoFrete tipo, CalculadoraFrete estrategia) {
        this.estrategias.put(tipo, estrategia);
    }

    @Override
    public BigDecimal calcular(Entrega entrega) {
        CalculadoraFrete estrategia = estrategias.get(entrega.getTipoFrete());
        if (estrategia == null) {
            throw new UnsupportedOperationException("Tipo de frete não suportado: " + entrega.getTipoFrete());
        }
        return estrategia.calcular(entrega);
    }
}

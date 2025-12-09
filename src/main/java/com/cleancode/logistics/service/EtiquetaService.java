package com.cleancode.logistics.service;

import com.cleancode.logistics.model.Entrega;
import java.math.BigDecimal;

/**
 * Serviço responsável pela geração de etiquetas e resumos de pedidos.
 * Utiliza Injeção de Dependência para obter a estratégia de cálculo de frete.
 */
public class EtiquetaService {
    private final CalculadoraFrete calculadoraFrete;

    // Injeção de dependência via construtor
    public EtiquetaService(CalculadoraFrete calculadoraFrete) {
        if (calculadoraFrete == null) {
            throw new IllegalArgumentException("CalculadoraFrete não pode ser nula.");
        }
        this.calculadoraFrete = calculadoraFrete;
    }

    public String gerarEtiqueta(Entrega entrega) {
        BigDecimal valorFrete = calculadoraFrete.calcular(entrega);
        return "Destinatário: " + entrega.getDestinatario() + "\n" +
                "Endereço: " + entrega.getEndereco() + "\n" +
                "Tipo de Frete: " + entrega.getTipoFrete() + "\n" +
                "Valor do Frete: R$" + valorFrete;
    }

    public String gerarResumoPedido(Entrega entrega) {
        BigDecimal valorFrete = calculadoraFrete.calcular(entrega);
        return "Pedido para " + entrega.getDestinatario() +
                " com frete tipo " + entrega.getTipoFrete() +
                " no valor de R$" + valorFrete;
    }
}

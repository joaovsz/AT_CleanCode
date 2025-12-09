package com.cleancode.logistics;

import com.cleancode.logistics.model.Entrega;
import com.cleancode.logistics.model.TipoFrete;
import com.cleancode.logistics.service.CalculadoraFrete;
import com.cleancode.logistics.service.SeletorCalculadoraFrete;
import com.cleancode.logistics.service.EtiquetaService;

public class MainLogistics {
    public static void main(String[] args) {
        // 1. Configuração de Dependências (Injeção de Dependência Manual)
        // Em um sistema real, isso seria feito por um framework (Spring)
        CalculadoraFrete calculadora = new SeletorCalculadoraFrete();
        EtiquetaService service = new EtiquetaService(calculadora);

        try {
            // 2. Criação de Entregas (Imutáveis e Validadas)
            System.out.println("--- Teste 1: Criação e Cálculo de Frete ---");

            Entrega entrega1 = new Entrega("Rua A, 100", 10.0, TipoFrete.PADRAO, "João Silva");
            System.out.println("Entrega 1 Criada: " + entrega1);
            System.out.println(service.gerarEtiqueta(entrega1));
            System.out.println();

            Entrega entrega2 = new Entrega("Av. B, 200", 5.0, TipoFrete.EXPRESSO, "Maria Souza");
            System.out.println("Entrega 2 Criada: " + entrega2);
            System.out.println(service.gerarResumoPedido(entrega2));
            System.out.println();

            // 3. Teste de Imutabilidade
            System.out.println("--- Teste 2: Imutabilidade ---");
            Entrega entregaOriginal = new Entrega("Rua Original, 1", 2.0, TipoFrete.ECONOMICO, "Teste Imutabilidade");
            Entrega entregaModificada = entregaOriginal.comPeso(5.0);

            System.out.println("Original: " + entregaOriginal);
            System.out.println("Modificada: " + entregaModificada);

            if (entregaOriginal != entregaModificada &&
                    entregaOriginal.getPeso() == 2.0 &&
                    entregaModificada.getPeso() == 5.0) {
                System.out.println("SUCESSO: A entrega original permaneceu inalterada.");
            } else {
                System.out.println("FALHA: A imutabilidade foi violada.");
            }
            System.out.println();

            // 4. Teste de Validação (Fail Fast)
            System.out.println("--- Teste 3: Validação (Fail Fast) ---");
            try {
                new Entrega(null, 10.0, TipoFrete.PADRAO, "Inválido");
            } catch (IllegalArgumentException e) {
                System.out.println("SUCESSO: Validação de endereço nulo capturada: " + e.getMessage());
            }

            try {
                new Entrega("Rua C", -5.0, TipoFrete.PADRAO, "Inválido");
            } catch (IllegalArgumentException e) {
                System.out.println("SUCESSO: Validação de peso negativo capturada: " + e.getMessage());
            }

        } catch (Exception e) {
            System.err.println("Erro inesperado na demonstração: " + e.getMessage());
            e.printStackTrace();
        }

    }
}

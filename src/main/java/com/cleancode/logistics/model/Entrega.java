package com.cleancode.logistics.model;

import java.util.Objects;

/**
 * Representa uma entrega imutável no sistema.
 * Garante validação de dados no momento da construção (Fail Fast).
 */
public final class Entrega {
    private final String endereco;
    private final double peso; // Mantendo double por simplicidade física, mas validado
    private final TipoFrete tipoFrete;
    private final String destinatario;

    public Entrega(String endereco, double peso, TipoFrete tipoFrete, String destinatario) {
        validarCampos(endereco, peso, tipoFrete, destinatario);
        this.endereco = endereco;
        this.peso = peso;
        this.tipoFrete = tipoFrete;
        this.destinatario = destinatario;
    }

    private void validarCampos(String endereco, double peso, TipoFrete tipoFrete, String destinatario) {
        if (endereco == null || endereco.trim().isEmpty()) {
            throw new IllegalArgumentException("O endereço não pode ser nulo ou vazio.");
        }
        if (peso <= 0) {
            throw new IllegalArgumentException("O peso deve ser maior que zero.");
        }
        if (tipoFrete == null) {
            throw new IllegalArgumentException("O tipo de frete é obrigatório.");
        }
        if (destinatario == null || destinatario.trim().isEmpty()) {
            throw new IllegalArgumentException("O destinatário não pode ser nulo ou vazio.");
        }
    }

    public String getEndereco() {
        return endereco;
    }

    public double getPeso() {
        return peso;
    }

    public TipoFrete getTipoFrete() {
        return tipoFrete;
    }

    public String getDestinatario() {
        return destinatario;
    }

    // Exemplo de método que retornaria uma nova instância se precisássemos alterar
    // algo (Imutabilidade)
    public Entrega comPeso(double novoPeso) {
        return new Entrega(this.endereco, novoPeso, this.tipoFrete, this.destinatario);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Entrega entrega = (Entrega) o;
        return Double.compare(entrega.peso, peso) == 0 &&
                Objects.equals(endereco, entrega.endereco) &&
                tipoFrete == entrega.tipoFrete &&
                Objects.equals(destinatario, entrega.destinatario);
    }

    @Override
    public int hashCode() {
        return Objects.hash(endereco, peso, tipoFrete, destinatario);
    }

    @Override
    public String toString() {
        return "Entrega{" +
                "destinatario='" + destinatario + '\'' +
                ", endereco='" + endereco + '\'' +
                ", peso=" + peso +
                ", tipoFrete=" + tipoFrete +
                '}';
    }
}

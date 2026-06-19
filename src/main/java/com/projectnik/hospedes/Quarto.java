package com.projectnik.hospedes;

import java.util.UUID;

public class Quarto {
    private final String id = UUID.randomUUID().toString().substring(0,12).toUpperCase();
    private int numero;
    private double precoDiaria;

    public Quarto (int numero, double precoDiaria){
        this.numero = numero;
        this.precoDiaria = precoDiaria;
    }

    @Override
    public String toString() {
        return String.format("""
                --------------------------
                ID do Quarto: %s
                Número: %d
                Preço da Diária: %.2f
                --------------------------
                """, id, numero, precoDiaria);
    }

    public int getNumero() {
        return numero;
    }

    public double getPrecoDiaria() {
        return precoDiaria;
    }
}

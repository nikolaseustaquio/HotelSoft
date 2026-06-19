package com.projectnik.hospedes;

import com.projectnik.Hospede;
import com.projectnik.Reservavel;

public class HospedeComum extends Hospede implements Reservavel {

    public HospedeComum (String nome, String email){
        super(nome, email);
    }

    @Override
    public boolean reservar(int dias, Quarto quarto) {
        double total = dias * quarto.getPrecoDiaria();
        System.out.printf("""
                ----------------------------------
                Reserva Confirmada!
                
                Quarto: %d
                Dias: %d
                Total: R$ %.2f
                ----------------------------------
                """, quarto.getNumero(), dias, total);
        return true;
    }

    @Override
    public boolean cancelar() {
        System.out.println("Reserva cancelada com sucesoo!");
        return true;
    }

    @Override
    public String getTipo() {
        return "Comum";
    }
}

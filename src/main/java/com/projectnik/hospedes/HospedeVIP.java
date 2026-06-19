package com.projectnik.hospedes;

import com.projectnik.Hospede;
import com.projectnik.Reservavel;

public class HospedeVIP extends Hospede implements Reservavel {

    public HospedeVIP (String nome, String email){
        super(nome, email);
    }
    @Override
    public boolean reservar(int dias, Quarto quarto) {
        double descontoVip = dias * (quarto.getPrecoDiaria() * 0.3);
        double total = dias * quarto.getPrecoDiaria() - descontoVip;
        System.out.printf("""
                ----------------------------------
                Reserva Confirmada!
                
                Quarto: %d
                Dias: %d
                Desconto Exclusivo VIP: R$ %.2f
                Total: R$ %.2f
                ----------------------------------
                """, quarto.getNumero(), dias, descontoVip, total);
        return true;
    }

    @Override
    public boolean cancelar() {
        return true;
    }

    @Override
    public String getTipo() {
        return "VIP";
    }
}

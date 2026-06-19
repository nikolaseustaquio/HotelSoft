package com.projectnik;

import com.projectnik.hospedes.Quarto;

public interface Reservavel {
    boolean reservar(int dias, Quarto quarto);
    boolean cancelar();
}

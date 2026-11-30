package com.github.matheuscslago.topicos.collections.controleReservas.domain;

import java.util.Comparator;

public class ReservaPorDuracao implements Comparator<Reserva> {
    @Override
    public int compare(Reserva o1, Reserva o2) {
        return Integer.compare(o1.getDuracao(), o2.getDuracao());
    }
}

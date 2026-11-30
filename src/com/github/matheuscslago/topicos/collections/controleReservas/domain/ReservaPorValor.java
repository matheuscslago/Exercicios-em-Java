package com.github.matheuscslago.topicos.collections.controleReservas.domain;

import java.util.Comparator;

public class ReservaPorValor implements Comparator<Reserva> {
    @Override
    public int compare(Reserva o1, Reserva o2) {
        return Double.compare(o1.getValorTotal(), o2.getValorTotal());
    }
}

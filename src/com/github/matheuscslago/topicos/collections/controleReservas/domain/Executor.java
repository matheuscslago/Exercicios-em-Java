package com.github.matheuscslago.topicos.collections.controleReservas.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Executor {
    private final List<Reserva> reservas = new ArrayList<>();

    public void adicionarReserva(Reserva reserva) {
        if (reserva == null) {
            throw new IllegalArgumentException("Reserva inválida");
        }
        reservas.add(reserva);
    }

    public int buscarReserva(Reserva reserva1) {
        Objects.requireNonNull(reserva1);
        return Collections.binarySearch(reservas, reserva1, Reserva::compareTo);
    }
        public void limpar () {
            reservas.removeIf(reserva -> reserva.getDuracao() > 5);
        }

        public void exibirLista () {
            for (Reserva reserva : reservas) {
                System.out.println(reserva);
            }
        }

        public void ordenar () {
            reservas.sort(null);
        }

        public void ordenarPorValor () {
            reservas.sort(new ReservaPorValor());
        }

        public void ordenarPorDuracao () {
            reservas.sort(new ReservaPorDuracao());
        }
    }

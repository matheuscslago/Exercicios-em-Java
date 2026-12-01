package com.github.matheuscslago.topicos.collections.controleReservas.testes;

import com.github.matheuscslago.topicos.collections.controleReservas.domain.Executor;
import com.github.matheuscslago.topicos.collections.controleReservas.domain.Reserva;

public class Main {
    static void main(String[] args) {
        try{
            Reserva r1 = new Reserva("ipoadn", "Vimitik", 2, 1612.00);
            Reserva r2 = new Reserva("apofng", "Mivitk", 6, 100.0);
            Reserva r3 = new Reserva("123ni0", "Hadock", 1, 25000.0);
            Reserva r4 = new Reserva("102nni", "noir", 10, 1.50);

            Executor executor = new Executor();
            executor.adicionarReserva(r1);
            executor.adicionarReserva(r2);
            executor.adicionarReserva(r3);
            executor.adicionarReserva(r4);

            executor.ordenar();

            System.out.println("Ordenado pela Classe");
            executor.exibirLista();

            System.out.println("\nOrdenado pelo Valor");
            executor.ordenarPorValor();
            executor.exibirLista();

            System.out.println("\nOrdenado pela Duração");
            executor.ordenarPorDuracao();
            executor.exibirLista();

            System.out.println("\nBuscando reserva por posição");
            executor.ordenar();
            System.out.println(executor.buscarReserva(r1));

            System.out.println("\nNovo Limite de Duração [5]");
            executor.limpar();
            executor.exibirLista();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}

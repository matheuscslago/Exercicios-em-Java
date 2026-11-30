package com.github.matheuscslago.topicos.collections.controleReservas.domain;

import java.util.Objects;

public class Reserva implements Comparable<Reserva>{
    private final String codigo;
    private final String nomeCliente;
    private final int duracao;
    private double valorTotal;

    public Reserva(String codigo, String nomeCliente, int duracao, double valorTotal) {
        if(codigo == null || codigo.trim().isEmpty()){
            throw new IllegalArgumentException("Código Inválido!");
        }
        if(nomeCliente == null || nomeCliente.trim().isEmpty()){
            throw new IllegalArgumentException("Nome Inválido!");
        }
        if(duracao <= 0){
            throw new IllegalArgumentException("Duração deve ser positiva!");
        }
        if(valorTotal < 0){
            throw new IllegalArgumentException("Valor total deve ser positivo e maior que zero!");
        }
        this.codigo = codigo;
        this.nomeCliente = nomeCliente;
        this.duracao = duracao;
        this.valorTotal = valorTotal;
    }

    @Override
    public String toString() {
        return "[ " +
                "Código = " + codigo +
                " | Nome Cliente = " + nomeCliente +
                " | Duração = " + duracao +
                " | Valor Total = " + valorTotal +
                " ]";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Reserva reserva = (Reserva) o;
        return Objects.equals(codigo, reserva.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(codigo);
    }

    @Override
    public int compareTo(Reserva o) {
        return getCodigo().compareTo(o.getCodigo());
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public int getDuracao() {
        return duracao;
    }

    public double getValorTotal() {
        return valorTotal;
    }
}

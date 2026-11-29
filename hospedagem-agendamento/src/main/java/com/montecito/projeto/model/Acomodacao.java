package com.montecito.projeto.model;

import com.montecito.projeto.annotation.Id;

import java.io.Serializable;

public class Acomodacao implements Serializable {
    @Id
    private int id;
    private int num;
    private double precoDaDiaria;

    public Acomodacao(int num, double preco) {
        this.num = num;
        this.precoDaDiaria = preco;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNumDoQuarto() {
        return num;
    }

    public void setNumDoQuarto(int num) {
        this.num = num;
    }

    public double getPrecoDaDiaria() {
        return precoDaDiaria;
    }

    public void setPrecoDaDiaria(double precoDaDiaria) {
        this.precoDaDiaria = precoDaDiaria;
    }

    @Override
    public String toString() {
        return "Acomodacao{" +
                "id=" + id +
                ", numDoQuarto=" + num +
                ", preco=" + precoDaDiaria +
                '}';
    }
}

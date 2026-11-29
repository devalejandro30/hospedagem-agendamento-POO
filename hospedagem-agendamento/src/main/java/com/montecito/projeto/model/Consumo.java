package com.montecito.projeto.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Consumo implements Serializable {
    private int qtde;
    private LocalDateTime horaConsumo;
    private Produto produto;
    private double preco;


    public Consumo(int qtde, Produto produto) {
        this.qtde = qtde;
        this.produto = produto;
        this.preco = produto.getPreco();
        this.horaConsumo = LocalDateTime.now();
    }

    public LocalDateTime getHoraConsumo() {
        return horaConsumo;
    }

    public void setHoraConsumo(LocalDateTime horaConsumo) {
        this.horaConsumo = horaConsumo;
    }

    public int getQtde() {
        return qtde;
    }

    public void setQtde(int qtde) {
        this.qtde = qtde;
    }

    public Produto getProduto() {
        return produto;
    }

    public double getPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return "Produto = " + produto.getNome() + "  Qtd = " + qtde +
                "  Hora = " + horaConsumo;
    }
}

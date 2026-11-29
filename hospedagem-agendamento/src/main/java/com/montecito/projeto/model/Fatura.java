package com.montecito.projeto.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Fatura implements Serializable {
    private double valorPago;
    private LocalDateTime dataPagamento;

    public Fatura(double valorPago) {
        this.valorPago = valorPago;
        this.dataPagamento = LocalDateTime.now();
    }

    public double getValorPago() {
        return valorPago;
    }

    public LocalDateTime getDataPagamento() {
        return dataPagamento;
    }
}

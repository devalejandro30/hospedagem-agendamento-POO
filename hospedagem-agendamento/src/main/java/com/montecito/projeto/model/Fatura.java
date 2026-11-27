package com.montecito.projeto.model;

import java.time.LocalDateTime;

public class Fatura {
    private double valorPago;
    private LocalDateTime dataPagamento;

    public Fatura(double valorPago, LocalDateTime dataPagamento) {
        this.valorPago = valorPago;
        this.dataPagamento = LocalDateTime.now();
    }

    public double getValorPago() {
        return valorPago;
    }

    public void setValorPago(double valorPago) {
        this.valorPago = valorPago;
    }
}

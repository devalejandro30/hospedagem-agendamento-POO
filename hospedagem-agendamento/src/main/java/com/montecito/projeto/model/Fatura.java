package com.montecito.projeto.model;

import com.montecito.projeto.util.Util;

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

    @Override
    public String toString() {
        return "Valor pago: " + Util.formatarMoeda(valorPago)
                + " | Data do pagamento: " + Util.formatarDataHora(dataPagamento);
    }
}

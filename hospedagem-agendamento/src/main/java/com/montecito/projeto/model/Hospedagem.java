package com.montecito.projeto.model;

import com.montecito.projeto.annotation.Id;
import com.montecito.projeto.util.Util;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Hospedagem implements Serializable {
    @Id
    private int id;
    private Cliente cliente;
    private Acomodacao acomodacao;
    private List<Consumo> consumos = new ArrayList<>();
    private Fatura fatura;
    private LocalDateTime dataHoraEntPrevista;
    private LocalDateTime dataHoraEntReal;
    private LocalDateTime dataHoraSaidaPrevista;
    private LocalDateTime dataHoraSaidaReal;

    public Hospedagem(Cliente cliente, Acomodacao acomodacao, LocalDateTime dataHoraEntPrevista, LocalDateTime dataHoraSaidaPrevista) {
        this.cliente = cliente;
        this.acomodacao = acomodacao;
        this.dataHoraEntPrevista = dataHoraEntPrevista;
        this.dataHoraSaidaPrevista = dataHoraSaidaPrevista;
    }

    public LocalDateTime getDataHoraEntPrevista() {
        return dataHoraEntPrevista;
    }

    public void setDataHoraEntPrevista(LocalDateTime dataHoraEntPrevista) {
        this.dataHoraEntPrevista = dataHoraEntPrevista;
    }

    public LocalDateTime getDataHoraEntReal() {
        return dataHoraEntReal;
    }

    public void setDataHoraEntReal(LocalDateTime dataHoraEntReal) {
        this.dataHoraEntReal = dataHoraEntReal;
    }

    public LocalDateTime getDataHoraSaidaPrevista() {
        return dataHoraSaidaPrevista;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Acomodacao getAcomodacao() {
        return acomodacao;
    }

    public void setDataHoraSaidaPrevista(LocalDateTime dataHoraSaidaPrevista) {
        this.dataHoraSaidaPrevista = dataHoraSaidaPrevista;
    }

    public LocalDateTime getDataHoraSaidaReal() {
        return dataHoraSaidaReal;
    }

    public void setDataHoraSaidaReal(LocalDateTime dataHoraSaidaReal) {
        this.dataHoraSaidaReal = dataHoraSaidaReal;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Fatura getFatura() {
        return fatura;
    }

    public void setFatura(Fatura fatura) {
        this.fatura = fatura;
    }

    public void adicionarConsumo(Consumo consumo) {
        consumos.add(consumo);
    }

    public List<Consumo> getConsumos() {
        return consumos;
    }

    public LocalDateTime getDataHoraSaidaEfetiva(){
        return dataHoraSaidaReal != null ? dataHoraSaidaReal : dataHoraSaidaPrevista;
    }



    @Override
    public String toString() {
        return "Hospedagem " + id + " - " + getStatus() +
                "\n  Cliente:  " + cliente.getNome() +
                "\n  Quarto:   " + acomodacao.getNumDoQuarto() +
                "\n  Previsto: " + Util.formatarDataHora(dataHoraEntPrevista)
                + " até " + Util.formatarDataHora(dataHoraSaidaPrevista) +
                "\n  Check-in: " + Util.formatarDataHora(dataHoraEntReal) +
                "\n  Check-out: " + Util.formatarDataHora(dataHoraSaidaReal);
    }

    public String getStatus() {
        if (dataHoraEntReal == null)
            return "Reservada";
        if (dataHoraSaidaReal == null)
            return "Em andamento";
        return "Finalizada";
    }

}

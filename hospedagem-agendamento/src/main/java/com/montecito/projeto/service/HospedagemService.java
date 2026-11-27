package com.montecito.projeto.service;

import com.montecito.projeto.annotation.Autowired;
import com.montecito.projeto.dao.HospedagemDao;
import com.montecito.projeto.exception.*;
import com.montecito.projeto.model.Cliente;
import com.montecito.projeto.model.Fatura;
import com.montecito.projeto.model.Hospedagem;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class HospedagemService {

    @Autowired
    private HospedagemDao hospedagemDao ;

    @Autowired
    private ConsumoService consumoService;

    public Hospedagem cadastrar(Hospedagem hospedagem){
        var entradaPrevista = hospedagem.getDataHoraEntPrevista();
        var saidaPrevista = hospedagem.getDataHoraSaidaPrevista();

        if (saidaPrevista.isBefore(entradaPrevista)){
            throw new DatasInvalidasException("Data de saída precisa ser depois da  data de entrada");
        }

        for (Hospedagem existente : hospedagemDao.recuperarPorAcomodacao(hospedagem.getAcomodacao())) {
            boolean conflita = hospedagem.getDataHoraEntPrevista().isBefore(existente.getDataHoraSaidaPrevista())
                    && hospedagem.getDataHoraSaidaPrevista().isAfter(existente.getDataHoraEntPrevista());
            if (conflita)
                throw new AcomodacaoIndisponivelException("Acomodacao indisponivel");
        }
        return hospedagemDao.cadastrar(hospedagem);
    }

    // entrada real
     public void fazerCheckIn(Hospedagem hospedagem){
        if (hospedagem.getDataHoraEntReal() != null){
            throw new CheckInInvalidoException("O check-in já foi realizado");
        }
        hospedagem.setDataHoraEntReal(LocalDateTime.now());
     }

     // saida real
    public void fazerCheckOut(Hospedagem hospedagem){
        if (hospedagem.getDataHoraEntReal() == null)
            throw new CheckOutInvalidoException("Não é possível fazer check-out sem check-in.");

        if (hospedagem.getDataHoraSaidaReal() != null){
            throw new CheckOutInvalidoException("O check-out já foi realizado");
        }
        hospedagem.setDataHoraSaidaReal(LocalDateTime.now());

    }

    public Hospedagem remover(Integer numero){
       var hospedagem = hospedagemDao.recuperar(numero)
               .orElseThrow(()-> new EntidadeNaoEncontradaException(
                   "Hospedagem de número="+ numero + "não encontrada."
               ));
       if (hospedagem.getDataHoraEntReal() != null){
           throw new CancelamentoInvalidoException("Essa hospedagem nao pode ser cancelada");
       }
       return hospedagemDao.remover(numero).orElseThrow();
    }


    public double calcularValorTotal(Integer numero) {
        Hospedagem h = hospedagemDao.recuperar(numero)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Hospedagem " + numero + " não encontrada."));

        LocalDateTime entrada = h.getDataHoraEntReal() != null
                ? h.getDataHoraEntReal() : h.getDataHoraEntPrevista();
        LocalDateTime saida = h.getDataHoraSaidaReal() != null
                ? h.getDataHoraSaidaReal() : h.getDataHoraSaidaPrevista();

        // calculando a dif entre as datas = diarias
        long diarias = Math.max(1, ChronoUnit.DAYS.between(
                entrada.toLocalDate(), saida.toLocalDate()));

        return h.getAcomodacao().getPrecoDaDiaria() * diarias
                + consumoService.totalPorHospedagem(h);
    }


    public List<Hospedagem> recuperarPorCliente(Cliente cliente){
        return hospedagemDao.recuperarPorCliente(cliente);
    }

    public List<Hospedagem> recuperarTodosAtivos() {
        return hospedagemDao.recuperarTodos().stream().
                filter(h -> h.getDataHoraEntReal() != null
                && h.getDataHoraSaidaReal() == null).toList();
    }

    public Hospedagem recuperar(Integer numero) {
        return hospedagemDao.recuperar(numero)
                .orElseThrow(()-> new EntidadeNaoEncontradaException(
                    "Hospedagem com número" + numero + "não encontrada"
                ));
    }

    public double calcularTotalPago(Hospedagem h) {
        return h.getFaturas().stream()
                .mapToDouble(Fatura::getValorPago)
                .sum();
    }

    public double calcularSaldo(Integer numero) {
        Hospedagem h = recuperar(numero);
        return calcularValorTotal(numero) - calcularTotalPago(h);
    }

    public List<Hospedagem> recuperarTodos() {
        return hospedagemDao.recuperarTodos();
    }
    public boolean vazio(){
        return hospedagemDao.vazio();
    }

}

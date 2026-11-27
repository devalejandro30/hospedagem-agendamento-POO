package com.montecito.projeto.service;

import com.montecito.projeto.annotation.Autowired;
import com.montecito.projeto.dao.AcomodacaoDao;

import com.montecito.projeto.dao.HospedagemDao;
import com.montecito.projeto.exception.AcomodacaoEmUsoException;
import com.montecito.projeto.exception.AcomodacaoJaExisteException;
import com.montecito.projeto.exception.DadosInvalidosException;
import com.montecito.projeto.exception.EntidadeNaoEncontradaException;
import com.montecito.projeto.model.Acomodacao;
import com.montecito.projeto.model.Hospedagem;

import java.time.LocalDateTime;
import java.util.List;

public class AcomodacaoService {

    @Autowired
    private AcomodacaoDao acomodacaoDao;

    @Autowired
    private HospedagemDao hospedagemDao;

    public Acomodacao cadastrar (Acomodacao acomodacao){
        var num = acomodacao.getNumDoQuarto();
        if (acomodacaoDao.existeNumeroQuarto(num)) {
            throw new AcomodacaoJaExisteException("Essa acomodacao já existe");
        }
        if (acomodacao.getPrecoDaDiaria() <= 0) {
            throw new DadosInvalidosException("Preço da acomodacao precisa ser maior que zero");
        }

        return acomodacaoDao.cadastrar(acomodacao);
    }

    public Acomodacao remover(Integer numero) throws AcomodacaoEmUsoException {
        Acomodacao acomodacao = acomodacaoDao.recuperar(numero)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Acomodação com número " + numero + " não encontrada."));

        for (Hospedagem h : hospedagemDao.recuperarPorAcomodacao(acomodacao)) {
            if (h.getDataHoraSaidaReal() == null)
                throw new AcomodacaoEmUsoException("Acomodação já está em uso ou tem reserva futura");
        }

        return acomodacaoDao.remover(numero).orElseThrow();
    }

    public List<Acomodacao> listarAcomodacoesDisponiveis(LocalDateTime entrada, LocalDateTime saida) {
        return acomodacaoDao.recuperarTodos().stream()
                .filter(a -> hospedagemDao.recuperarPorAcomodacao(a).stream()
                        // AcomodacaoService.listarAcomodacoesDisponiveis
                        .noneMatch(h -> entrada.isBefore(h.getDataHoraSaidaEfetiva())
                                && saida.isAfter(h.getDataHoraEntPrevista())))
                .toList();
        }

    public Acomodacao recuperar(Integer numero) {
        return acomodacaoDao.recuperar(numero)
                .orElseThrow(()-> new EntidadeNaoEncontradaException(
                    "Acomodação com número ="+ numero + "não encontrada."
                ));
    }

    public List<Acomodacao> recuperarTodos() {
        return acomodacaoDao.recuperarTodos();
    }

    public boolean vazio() {
        return acomodacaoDao.vazio();
    }

}

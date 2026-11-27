package com.montecito.projeto.service;

import com.montecito.projeto.annotation.Autowired;
import com.montecito.projeto.dao.ProdutoDao;
import com.montecito.projeto.exception.DadosInvalidosException;
import com.montecito.projeto.exception.EntidadeNaoEncontradaException;
import com.montecito.projeto.model.Produto;
import com.montecito.projeto.util.FabricaDeObjetos;

import java.util.List;

public class ProdutoService {
    @Autowired
    private ProdutoDao produtoDao;

    public Produto cadastrar(Produto produto){
        if ((produto.getNome() == null || produto.getNome().isBlank())){
            throw new DadosInvalidosException("Produto precisa ter algum nome");
        }
        if (produto.getPreco() <= 0){
            throw new DadosInvalidosException("Produto precisa ter valor maior que zero");
        }
        return produtoDao.cadastrar(produto);
    }

    public Produto remover(Integer numero) {
        return produtoDao.remover(numero)
                .orElseThrow(()-> new EntidadeNaoEncontradaException(
                    "Prduto de número"+ numero + "não encontrado"
                ));
    }

    public Produto recuperar(Integer numero) {
        return produtoDao.recuperar(numero)
                .orElseThrow(()-> new EntidadeNaoEncontradaException(
                        "Prduto de número"+ numero + "não encontrado"
                ));
    }

    public List<Produto> recuperarTodos() {
        return produtoDao.recuperarTodos();
    }

    public boolean vazio() {
        return produtoDao.vazio();
    }
}

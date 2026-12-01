package com.montecito.projeto.service;

import com.montecito.projeto.annotation.Autowired;
import com.montecito.projeto.dao.ClienteDao;
import com.montecito.projeto.dao.HospedagemDao;
import com.montecito.projeto.exception.ClienteComHospedagemException;
import com.montecito.projeto.exception.DadosInvalidosException;
import com.montecito.projeto.exception.EntidadeNaoEncontradaException;
import com.montecito.projeto.model.Cliente;
import com.montecito.projeto.util.FabricaDeObjetos;

import java.util.List;

public class ClienteService {

    @Autowired
    private ClienteDao clienteDao;
    @Autowired
    private HospedagemDao hospedagemDao;

    public Cliente cadastrar(Cliente cliente) {
        if (cliente.getNome() == null || cliente.getNome().isBlank())
            throw new DadosInvalidosException("O nome não pode ser vazio.");
        if (cliente.getEndereco() == null || cliente.getEndereco().isBlank())
            throw new DadosInvalidosException("O endereço não pode ser vazio.");
        if (clienteDao.buscaPorCpf(cliente))
            throw new DadosInvalidosException("Um cliente com esse CPF já foi cadastrado.");

        return clienteDao.cadastrar(cliente);
    }

    public Cliente remover(Integer numero) throws ClienteComHospedagemException {
        Cliente cliente = clienteDao.recuperar(numero).
                orElseThrow(()-> new EntidadeNaoEncontradaException(
                    "Cliente com número" + numero + " não encontrado."
                ));

        if (!hospedagemDao.recuperarPorCliente(cliente).isEmpty())
            throw new ClienteComHospedagemException("Clientes com hospedagens não podem ser removidos");

        return clienteDao.remover(numero).orElseThrow();
    }

    public Cliente recuperar(Integer numero) {
        return clienteDao.recuperar(numero)
                .orElseThrow(()-> new EntidadeNaoEncontradaException(
                    "Cliente com número=" + numero + " não encontrado."
                ));
    }

    public List<Cliente> recuperarTodos() {
        return clienteDao.recuperarTodos();
    }

    public boolean vazio() {
        return clienteDao.vazio();
    }
}
package com.montecito.projeto.dao.impl;

import com.montecito.projeto.dao.ClienteDao;
import com.montecito.projeto.model.Cliente;

import java.util.Objects;


public class ClienteDaoImpl extends DaoGenericoImpl<Cliente> implements ClienteDao {
    @Override
    public Boolean buscaPorCpf(Cliente cliente) {
        return map.values().stream() // evita a NullPointerException caso o cpf seja NULL
                .anyMatch(c -> Objects.equals(c.getCpf(), cliente.getCpf()));
    }
}

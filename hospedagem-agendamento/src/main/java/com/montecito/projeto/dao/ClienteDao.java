package com.montecito.projeto.dao;

import com.montecito.projeto.model.Cliente;

public interface ClienteDao extends DaoGenerico<Cliente> {

    Boolean buscaPorCpf(Cliente cliente);
}

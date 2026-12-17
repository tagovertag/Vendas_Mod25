package br.com.cris.services;

import br.com.cris.domain.Cliente;
import br.com.cris.exceptions.TipoChaveNaoEncontradaException;

public interface IClienteService {

    void salvar(Cliente cliente) throws TipoChaveNaoEncontradaException;

    Cliente buscarPorCpf(Long cpf);
}
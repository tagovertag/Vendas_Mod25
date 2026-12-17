package br.com.cris.services;

import br.com.cris.domain.Produto;
import br.com.cris.exceptions.TipoChaveNaoEncontradaException;

public interface IProdutoService {

    void salvar(Produto produto) throws TipoChaveNaoEncontradaException;

    Produto buscarPorCodigo(String codigo);
}
package br.com.cris.services;

import br.com.cris.dao.IProdutoDAO;
import br.com.cris.domain.Produto;
import br.com.cris.exceptions.TipoChaveNaoEncontradaException;

public class ProdutoService implements IProdutoService {

    private IProdutoDAO produtoDAO;

    public ProdutoService(IProdutoDAO produtoDAO) {
        this.produtoDAO = produtoDAO;
    }

    @Override
    public void salvar(Produto produto) throws TipoChaveNaoEncontradaException {
        produtoDAO.cadastrar(produto);
    }

    @Override
    public Produto buscarPorCodigo(String codigo) {
        return produtoDAO.consultar(codigo);
    }
}
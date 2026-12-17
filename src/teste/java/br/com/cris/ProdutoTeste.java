package br.com.cris;

import java.math.BigDecimal;

import org.junit.Assert;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;

import br.com.cris.dao.IProdutoDAO;
import br.com.cris.dao.ProdutoDAO;
import br.com.cris.domain.Produto;
import br.com.cris.exceptions.TipoChaveNaoEncontradaException;
import br.com.cris.services.IProdutoService;
import br.com.cris.services.ProdutoService;

public class ProdutoTeste {

    private IProdutoDAO dao;
    private IProdutoService produtoService;
    private Produto produto;

    @Before
    public void init() {

        dao = new ProdutoDAO();
        produtoService = new ProdutoService(dao);

        produto = new Produto();
        produto.setCodigo("P01");
        produto.setNome("Notebook");
        produto.setDescricao("Notebook Dell");
        produto.setValor(new BigDecimal("3500.00"));

        dao.excluir(produto.getCodigo());
    }

    @After
    public void finalizar() {
        dao.excluir("P01");
    }

    @Test
    public void cadastrarProduto()
            throws TipoChaveNaoEncontradaException {

        Boolean resultado = dao.cadastrar(produto);

        Assert.assertTrue(resultado);
    }

    @Test
    public void pesquisarProduto()
            throws TipoChaveNaoEncontradaException {

        produtoService.salvar(produto);

        Produto produtoConsultado =
                produtoService.buscarPorCodigo(produto.getCodigo());

        Assert.assertNotNull(produtoConsultado);
        Assert.assertEquals("Notebook", produtoConsultado.getNome());
    }

    @Test
    public void cadastrarProdutoDuplicado()
            throws TipoChaveNaoEncontradaException {

        dao.cadastrar(produto);

        Assert.assertFalse(dao.cadastrar(produto));
    }

    @Test
    public void excluirProduto()
            throws TipoChaveNaoEncontradaException {

        dao.cadastrar(produto);

        dao.excluir(produto.getCodigo());

        Assert.assertNull(dao.consultar(produto.getCodigo()));
    }

    @Test
    public void alterarProduto()
            throws TipoChaveNaoEncontradaException {

        dao.cadastrar(produto);

        Produto produtoAlterado = new Produto();

        produtoAlterado.setCodigo("P01");
        produtoAlterado.setNome("Notebook Gamer");
        produtoAlterado.setDescricao("Notebook Dell Gamer");
        produtoAlterado.setValor(new BigDecimal("4500.00"));

        dao.alterar(produtoAlterado);

        Produto produtoConsultado = dao.consultar("P01");

        Assert.assertEquals("Notebook Gamer",
                produtoConsultado.getNome());

        Assert.assertEquals(new BigDecimal("4500.00"),
                produtoConsultado.getValor());
    }

    @Test
    public void buscarTodosProdutos()
            throws TipoChaveNaoEncontradaException {

        dao.cadastrar(produto);

        Assert.assertTrue(dao.buscarTodos().contains(produto));
    }

    @Test(expected = TipoChaveNaoEncontradaException.class)
    public void cadastrarProdutoSemChave()
            throws TipoChaveNaoEncontradaException {

        produto.setCodigo(null);

        dao.cadastrar(produto);
    }
}
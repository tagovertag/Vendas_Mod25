package br.com.cris;

import org.junit.Assert;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;

import br.com.cris.dao.ClienteDAO;
import br.com.cris.dao.IClienteDAO;
import br.com.cris.domain.Cliente;
import br.com.cris.exceptions.TipoChaveNaoEncontradaException;
import br.com.cris.services.ClienteService;
import br.com.cris.services.IClienteService;

public class ClienteTeste {

    private IClienteService clienteService;
    private IClienteDAO dao;
    private Cliente cliente;

    @Before
    public void init() {

        dao = new ClienteDAO();
        clienteService = new ClienteService(dao);

        cliente = new Cliente();
        cliente.setNome("Cristian");
        cliente.setCpf(12312312312L);
        cliente.setTel(99999999L);
        cliente.setEnd("End");
        cliente.setNumero(10);
        cliente.setCidade("Ituporanga");
        cliente.setEstado("SC");

        dao.excluir(cliente.getCpf());
    }

    @After
    public void finalizar() {
        dao.excluir(12312312312L);
    }

    @Test
    public void pesquisarCliente() throws TipoChaveNaoEncontradaException {

        clienteService.salvar(cliente);

        Cliente clienteConsultado =
                clienteService.buscarPorCpf(cliente.getCpf());

        Assert.assertNotNull(clienteConsultado);
        Assert.assertEquals("Cristian", clienteConsultado.getNome());
    }

    @Test
    public void cadastrarCliente() throws TipoChaveNaoEncontradaException {

        Boolean resultado = dao.cadastrar(cliente);

        Assert.assertTrue(resultado);
    }

    @Test
    public void cadastrarClienteDuplicado()
            throws TipoChaveNaoEncontradaException {

        dao.cadastrar(cliente);

        Assert.assertFalse(dao.cadastrar(cliente));
    }

    @Test
    public void excluirCliente() throws TipoChaveNaoEncontradaException {

        dao.cadastrar(cliente);
        dao.excluir(cliente.getCpf());

        Cliente clienteConsultado = dao.consultar(cliente.getCpf());

        Assert.assertNull(clienteConsultado);
    }

    @Test
    public void alterarCliente() throws TipoChaveNaoEncontradaException {

        dao.cadastrar(cliente);

        Cliente clienteAlterado = new Cliente();
        clienteAlterado.setCpf(cliente.getCpf());
        clienteAlterado.setNome("Cristian Lunardini");

        dao.alterar(clienteAlterado);

        Cliente clienteConsultado = dao.consultar(cliente.getCpf());

        Assert.assertEquals("Cristian Lunardini",
                clienteConsultado.getNome());
    }

    @Test
    public void buscarTodosClientes()
            throws TipoChaveNaoEncontradaException {

        dao.cadastrar(cliente);

        Assert.assertTrue(dao.buscarTodos().contains(cliente));
    }

    @Test(expected = TipoChaveNaoEncontradaException.class)
    public void cadastrarClienteSemChave()
            throws TipoChaveNaoEncontradaException {

        cliente.setCpf(null);

        dao.cadastrar(cliente);
    }
}
package br.com.cris.dao;

import java.util.Collection;

import br.com.cris.domain.Cliente;
import br.com.cris.exceptions.TipoChaveNaoEncontradaException;
import br.com.cris.generic.GenericDAO;

public class ClienteDAO extends GenericDAO<Cliente, Long>
        implements IClienteDAO {

    public ClienteDAO() {
        super();
    }

    @Override
    public Class<Cliente> getTipoClasse() {
        return Cliente.class;
    }

    @Override
    public void atualizarDados(Cliente entity, Cliente entityCadastrado) {

        entityCadastrado.setNome(entity.getNome());
        entityCadastrado.setCpf(entity.getCpf());
        entityCadastrado.setTel(entity.getTel());
        entityCadastrado.setEnd(entity.getEnd());
        entityCadastrado.setNumero(entity.getNumero());
        entityCadastrado.setCidade(entity.getCidade());
        entityCadastrado.setEstado(entity.getEstado());
    }
}

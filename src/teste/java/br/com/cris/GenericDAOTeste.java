package br.com.cris;

import org.junit.Test;

import br.com.cris.dao.Persistente;
import br.com.cris.generic.GenericDAO;
import br.com.cris.exceptions.TipoChaveNaoEncontradaException;

public class GenericDAOTeste {

    public static class EntidadeSemChave implements Persistente {

        private Long id = 1L;

        public Long getId() {
            return id;
        }
    }

    public static class EntidadeDAO
            extends GenericDAO<EntidadeSemChave, Long> {

        @Override
        public Class<EntidadeSemChave> getTipoClasse() {
            return EntidadeSemChave.class;
        }

        @Override
        public void atualizarDados(EntidadeSemChave entity,
                EntidadeSemChave entityCadastrado) {
        }
    }

    @Test(expected = TipoChaveNaoEncontradaException.class)
    public void testarEntidadeSemAnnotation()
            throws TipoChaveNaoEncontradaException {

        EntidadeDAO dao = new EntidadeDAO();

        EntidadeSemChave entidade = new EntidadeSemChave();

        dao.cadastrar(entidade);
    }
}
package br.com.cris.generic;

import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

import br.com.cris.tipoChave.TipoChave;
import br.com.cris.exceptions.TipoChaveNaoEncontradaException;

import br.com.cris.dao.Persistente;

public abstract class GenericDAO<T extends Persistente, E extends Serializable>
        implements IGenericDAO<T, E> {

    private SingletonMap singletonMap;

    private Map<E, T> mapaInterno;

    public abstract Class<T> getTipoClasse();

    public abstract void atualizarDados(T entity, T entityCadastrado);

    @SuppressWarnings("unchecked")
    public GenericDAO() {

        this.singletonMap = SingletonMap.getInstance();

        Class<T> tipoClasse = Objects.requireNonNull(getTipoClasse());

        this.mapaInterno =
                (Map<E, T>) singletonMap.getMap().get(tipoClasse);

        if (this.mapaInterno == null) {

            this.mapaInterno = new HashMap<>();

            singletonMap.getMap().put(tipoClasse, mapaInterno);
        }
        
    }
    
    
    
    @SuppressWarnings("unchecked")
    public E getChave(T entity) throws TipoChaveNaoEncontradaException {

        Field[] fields = entity.getClass().getDeclaredFields();

        for (Field field : fields) {

            if (field.isAnnotationPresent(TipoChave.class)) {

                TipoChave tipoChave = field.getAnnotation(TipoChave.class);

                String nomeMetodo = tipoChave.value();

                try {

                    Method method = entity.getClass().getMethod(nomeMetodo);

                    E chave = (E) method.invoke(entity);

                    if (chave == null) {
                        throw new TipoChaveNaoEncontradaException(
                            "A chave não pode ser nula"
                        );
                    }

                    return chave;

                } catch (ReflectiveOperationException e) {

                    throw new TipoChaveNaoEncontradaException(
                        "Erro ao obter a chave da entidade", e
                    );
                }
            }
        }

        throw new TipoChaveNaoEncontradaException(
            "Chave principal não encontrada"
        );
    }
    
    
    
    @Override
    public Boolean cadastrar(T entity) throws TipoChaveNaoEncontradaException {

        E chave = getChave(entity);

        if (mapaInterno.containsKey(chave)) {
            return false;
        }

        mapaInterno.put(chave, entity);

        return true;
    } 
    
    @Override
    public T consultar(E valor) {
        return mapaInterno.get(valor);
    }

    @Override
    public void alterar(T entity) throws TipoChaveNaoEncontradaException {

        E chave = getChave(entity);

        T objetoCadastrado = mapaInterno.get(chave);

        if (objetoCadastrado != null) {
            atualizarDados(entity, objetoCadastrado);
        }
    }

    @Override
    public void excluir(E valor) {
        mapaInterno.remove(valor);
    }

    @Override
    public Collection<T> buscarTodos() {
        return mapaInterno.values();
    }
}
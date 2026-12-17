package br.com.cris.exceptions;

public class TipoChaveNaoEncontradaException extends Exception{
	
    private static final long serialVersionUID = 1L;

    public TipoChaveNaoEncontradaException(String mensagem) {
        super(mensagem);
    }

    public TipoChaveNaoEncontradaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }

}

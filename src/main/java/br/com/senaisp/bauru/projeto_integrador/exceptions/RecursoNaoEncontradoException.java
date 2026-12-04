package br.com.senaisp.bauru.projeto_integrador.exceptions;

public class RecursoNaoEncontradoException extends RuntimeException {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}


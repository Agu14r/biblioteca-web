package br.edu.biblioteca.exception;

/** Lançada quando um dado digitado pelo usuário é inválido. */
public class ValidacaoException extends BibliotecaException {

    private static final long serialVersionUID = 1L;

    public ValidacaoException(String mensagem) {
        super(mensagem);
    }
}

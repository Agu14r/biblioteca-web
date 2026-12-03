package br.edu.biblioteca.exception;

/**
 * Exceção base do sistema. É "checked" (estende Exception), então o
 * compilador obriga quem chama a tratar com try/catch ou declarar throws.
 */
public class BibliotecaException extends Exception {

    private static final long serialVersionUID = 1L;

    public BibliotecaException(String mensagem) {
        super(mensagem);
    }
}

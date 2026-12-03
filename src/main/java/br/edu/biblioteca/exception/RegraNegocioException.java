package br.edu.biblioteca.exception;

/**
 * Lançada quando os dados são válidos, mas a operação viola uma regra
 * do negócio (ex.: item já emprestado, limite de empréstimos atingido).
 */
public class RegraNegocioException extends BibliotecaException {

    private static final long serialVersionUID = 1L;

    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }
}

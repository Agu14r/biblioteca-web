package br.edu.biblioteca.model;

import br.edu.biblioteca.exception.RegraNegocioException;

/**
 * INTERFACE: define um "contrato" que qualquer coisa que possa ser emprestada
 * precisa cumprir. Quem implementa é obrigado a escrever esses métodos.
 */
public interface Emprestavel {

    boolean isDisponivel();

    void emprestar() throws RegraNegocioException;

    void devolver();
}

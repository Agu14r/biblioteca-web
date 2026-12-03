package br.edu.biblioteca.repository;

import br.edu.biblioteca.model.Aluno;
import br.edu.biblioteca.model.Biblioteca;
import br.edu.biblioteca.model.Dvd;
import br.edu.biblioteca.model.Livro;
import br.edu.biblioteca.model.Professor;
import br.edu.biblioteca.model.Revista;

/**
 * Guarda os dados em memória (sem banco de dados), usando o padrão
 * Singleton: existe uma única Biblioteca para toda a aplicação.
 * Já começa com alguns dados de exemplo para facilitar a demonstração.
 */
public final class BibliotecaRepositorio {

    private static final Biblioteca INSTANCIA = criarComDadosIniciais();

    private BibliotecaRepositorio() {
    }

    public static Biblioteca getBiblioteca() {
        return INSTANCIA;
    }

    private static Biblioteca criarComDadosIniciais() {
        Biblioteca b = new Biblioteca("Biblioteca Central");

        b.adicionarItem(new Livro("Dom Casmurro", 1899, "Machado de Assis"));
        b.adicionarItem(new Livro("Código Limpo", 2008, "Robert C. Martin"));
        b.adicionarItem(new Revista("Superinteressante", 2024, 456));
        b.adicionarItem(new Dvd("Cosmos: Uma Odisseia do Espaço-Tempo", 2014, 572));

        b.adicionarUsuario(new Aluno("Ana Souza", "ana@email.com", "São Paulo", "SP", "2024001"));
        b.adicionarUsuario(new Professor("Carlos Lima", "carlos@email.com", "Campinas", "SP", "1234567"));

        return b;
    }
}

package br.edu.biblioteca.repository;

import java.time.LocalDate;

import br.edu.biblioteca.model.Aluno;
import br.edu.biblioteca.model.Biblioteca;
import br.edu.biblioteca.model.Dvd;
import br.edu.biblioteca.model.Emprestimo;
import br.edu.biblioteca.model.ItemAcervo;
import br.edu.biblioteca.model.Livro;
import br.edu.biblioteca.model.Professor;
import br.edu.biblioteca.model.Revista;
import br.edu.biblioteca.model.Usuario;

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

        ItemAcervo domCasmurro = new Livro("Dom Casmurro", 1899, "Machado de Assis");
        b.adicionarItem(domCasmurro);
        b.adicionarItem(new Livro("Código Limpo", 2008, "Robert C. Martin"));
        b.adicionarItem(new Revista("Superinteressante", 2024, 456));
        b.adicionarItem(new Dvd("Cosmos: Uma Odisseia do Espaço-Tempo", 2014, 572));

        Usuario ana = new Aluno("Ana Souza", "ana@email.com", "São Paulo", "SP", "2024001");
        b.adicionarUsuario(ana);
        b.adicionarUsuario(new Professor("Carlos Lima", "carlos@email.com", "Campinas", "SP", "1234567"));

        // Empréstimo feito há 10 dias por uma aluna (prazo 7) -> já está atrasado
        try {
            domCasmurro.emprestar();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
        b.adicionarEmprestimo(new Emprestimo(ana, domCasmurro, LocalDate.now().minusDays(10)));

        return b;
    }
}

package br.edu.biblioteca.service;

import java.time.LocalDate;
import java.util.List;

import br.edu.biblioteca.exception.RegraNegocioException;
import br.edu.biblioteca.exception.ValidacaoException;
import br.edu.biblioteca.model.Biblioteca;
import br.edu.biblioteca.model.Emprestimo;
import br.edu.biblioteca.model.ItemAcervo;
import br.edu.biblioteca.model.Usuario;
import br.edu.biblioteca.repository.BibliotecaRepositorio;

/** REGRAS DE NEGÓCIO de empréstimo e devolução. */
public class EmprestimoService {

    private final Biblioteca biblioteca = BibliotecaRepositorio.getBiblioteca();

    public List<Emprestimo> listar() {
        return biblioteca.getEmprestimos();
    }

    public long contarAtivos(Usuario usuario) {
        return biblioteca.getEmprestimos().stream()
                .filter(e -> e.isAtivo() && e.getUsuario().getId() == usuario.getId())
                .count();
    }

    public Emprestimo emprestar(String usuarioIdTxt, String itemIdTxt)
            throws ValidacaoException, RegraNegocioException {

        int usuarioId = Validador.inteiro("Usuário", usuarioIdTxt, 1, Integer.MAX_VALUE);
        int itemId = Validador.inteiro("Item", itemIdTxt, 1, Integer.MAX_VALUE);

        Usuario usuario = biblioteca.buscarUsuario(usuarioId)
                .orElseThrow(() -> new RegraNegocioException("Usuário não encontrado."));
        ItemAcervo item = biblioteca.buscarItem(itemId)
                .orElseThrow(() -> new RegraNegocioException("Item não encontrado."));

        // o limite muda conforme o tipo de usuário (polimorfismo)
        if (contarAtivos(usuario) >= usuario.getLimiteEmprestimos()) {
            throw new RegraNegocioException(usuario.getNome() + " (" + usuario.getTipo()
                    + ") já atingiu o limite de " + usuario.getLimiteEmprestimos() + " empréstimos.");
        }

        item.emprestar(); // lança RegraNegocioException se já estiver emprestado
        Emprestimo emprestimo = new Emprestimo(usuario, item, LocalDate.now());
        biblioteca.adicionarEmprestimo(emprestimo);
        return emprestimo;
    }

    public Emprestimo devolver(String emprestimoIdTxt, String dataTxt)
            throws ValidacaoException, RegraNegocioException {

        int id = Validador.inteiro("Empréstimo", emprestimoIdTxt, 1, Integer.MAX_VALUE);
        LocalDate data = Validador.data("Data de devolução", dataTxt);

        Emprestimo emprestimo = biblioteca.buscarEmprestimo(id)
                .orElseThrow(() -> new RegraNegocioException("Empréstimo não encontrado."));
        if (!emprestimo.isAtivo()) {
            throw new RegraNegocioException("Este empréstimo já foi devolvido.");
        }
        if (data.isBefore(emprestimo.getDataEmprestimo())) {
            throw new ValidacaoException("A data de devolução não pode ser anterior à data do empréstimo ("
                    + emprestimo.getDataEmprestimoFormatada() + ").");
        }

        emprestimo.registrarDevolucao(data);
        return emprestimo;
    }
}

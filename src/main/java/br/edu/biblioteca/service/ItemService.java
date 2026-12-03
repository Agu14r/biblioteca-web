package br.edu.biblioteca.service;

import java.time.Year;
import java.util.List;

import br.edu.biblioteca.exception.RegraNegocioException;
import br.edu.biblioteca.exception.ValidacaoException;
import br.edu.biblioteca.model.Biblioteca;
import br.edu.biblioteca.model.Dvd;
import br.edu.biblioteca.model.ItemAcervo;
import br.edu.biblioteca.model.Livro;
import br.edu.biblioteca.model.Revista;
import br.edu.biblioteca.repository.BibliotecaRepositorio;

/**
 * REGRAS DE NEGÓCIO dos itens do acervo. Não sabe nada de HTTP, HTML ou JSP:
 * recebe dados simples, valida e devolve objetos ou lança exceções.
 */
public class ItemService {

    private final Biblioteca biblioteca = BibliotecaRepositorio.getBiblioteca();

    public List<ItemAcervo> listar() {
        return biblioteca.getItens();
    }

    public List<ItemAcervo> listarDisponiveis() {
        return biblioteca.getItens().stream().filter(ItemAcervo::isDisponivel).toList();
    }

    public ItemAcervo cadastrar(String tipo, String tituloTxt, String anoTxt,
                                String autorTxt, String edicaoTxt, String duracaoTxt)
            throws ValidacaoException {

        String titulo = Validador.texto("Título", tituloTxt, 2, 120);
        int anoAtual = Year.now().getValue();
        int ano = Validador.inteiro("Ano", anoTxt, 1450, anoAtual);

        if (tipo == null) {
            throw new ValidacaoException("Selecione o tipo do item.");
        }

        // Cria o objeto da subclasse certa. Depois disso o resto do sistema
        // trata tudo como ItemAcervo (polimorfismo).
        ItemAcervo item = switch (tipo) {
            case "LIVRO" -> new Livro(titulo, ano, Validador.texto("Autor", autorTxt, 3, 100));
            case "REVISTA" -> new Revista(titulo, ano, Validador.inteiro("Edição", edicaoTxt, 1, 99999));
            case "DVD" -> new Dvd(titulo, ano, Validador.inteiro("Duração", duracaoTxt, 1, 1000));
            default -> throw new ValidacaoException("Tipo de item inválido: " + tipo);
        };

        biblioteca.adicionarItem(item);
        return item;
    }

    public void remover(String idTxt) throws ValidacaoException, RegraNegocioException {
        int id = Validador.inteiro("Id", idTxt, 1, Integer.MAX_VALUE);
        ItemAcervo item = biblioteca.buscarItem(id)
                .orElseThrow(() -> new RegraNegocioException("Item não encontrado."));
        if (!item.isDisponivel()) {
            throw new RegraNegocioException("Não é possível excluir \"" + item.getTitulo()
                    + "\": ele está emprestado.");
        }
        biblioteca.removerItem(id);
    }
}

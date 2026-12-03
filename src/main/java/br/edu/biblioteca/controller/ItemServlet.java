package br.edu.biblioteca.controller;

import java.io.IOException;

import br.edu.biblioteca.exception.RegraNegocioException;
import br.edu.biblioteca.exception.ValidacaoException;
import br.edu.biblioteca.model.ItemAcervo;
import br.edu.biblioteca.service.ItemService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * CONTROLADOR dos itens do acervo.
 * GET  /itens            -> lista os itens
 * GET  /itens?acao=novo  -> mostra o formulário
 * POST /itens            -> cadastra (ou exclui, se acao=excluir)
 */
@WebServlet("/itens")
public class ItemServlet extends BaseServlet {

    private static final long serialVersionUID = 1L;
    private final transient ItemService service = new ItemService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if ("novo".equals(req.getParameter("acao"))) {
            exibir(req, resp, "item-form");
        } else {
            listar(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if ("excluir".equals(req.getParameter("acao"))) {
            excluir(req, resp);
        } else {
            cadastrar(req, resp);
        }
    }

    private void listar(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("itens", service.listar());
        exibir(req, resp, "itens");
    }

    private void cadastrar(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            // 1) ENTRADA: lê os parâmetros enviados pelo formulário
            // 2) PROCESSAMENTO e VALIDAÇÃO: ficam no service
            ItemAcervo item = service.cadastrar(
                    req.getParameter("tipo"),
                    req.getParameter("titulo"),
                    req.getParameter("ano"),
                    req.getParameter("autor"),
                    req.getParameter("edicao"),
                    req.getParameter("duracao"));
            // 3) APRESENTAÇÃO: redireciona para a lista com mensagem de sucesso
            redirecionar(req, resp, "/itens", item.getTipo() + " \"" + item.getTitulo() + "\" cadastrado com sucesso!");
        } catch (ValidacaoException e) {
            // TRATAMENTO DE EXCEÇÃO: volta ao formulário mostrando o erro
            req.setAttribute("erro", e.getMessage());
            exibir(req, resp, "item-form");
        }
    }

    private void excluir(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            service.remover(req.getParameter("id"));
            redirecionar(req, resp, "/itens", "Item excluído.");
        } catch (ValidacaoException | RegraNegocioException e) {
            req.setAttribute("erro", e.getMessage());
            listar(req, resp);
        }
    }
}

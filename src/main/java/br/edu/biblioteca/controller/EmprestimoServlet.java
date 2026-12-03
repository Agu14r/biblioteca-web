package br.edu.biblioteca.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Locale;

import br.edu.biblioteca.exception.BibliotecaException;
import br.edu.biblioteca.model.Emprestimo;
import br.edu.biblioteca.service.EmprestimoService;
import br.edu.biblioteca.service.ItemService;
import br.edu.biblioteca.service.UsuarioService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * CONTROLADOR de empréstimos.
 * POST com acao=emprestar -> novo empréstimo
 * POST com acao=devolver  -> registra devolução e calcula a multa
 */
@WebServlet("/emprestimos")
public class EmprestimoServlet extends BaseServlet {

    private static final long serialVersionUID = 1L;
    private final transient EmprestimoService emprestimoService = new EmprestimoService();
    private final transient ItemService itemService = new ItemService();
    private final transient UsuarioService usuarioService = new UsuarioService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if ("novo".equals(req.getParameter("acao"))) {
            mostrarFormulario(req, resp);
        } else {
            listar(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String acao = req.getParameter("acao");
        if ("devolver".equals(acao)) {
            devolver(req, resp);
        } else {
            emprestar(req, resp);
        }
    }

    private void listar(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("emprestimos", emprestimoService.listar());
        req.setAttribute("hoje", LocalDate.now().toString());
        exibir(req, resp, "emprestimos");
    }

    private void mostrarFormulario(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("usuarios", usuarioService.listar());
        req.setAttribute("itensDisponiveis", itemService.listarDisponiveis());
        exibir(req, resp, "emprestimo-form");
    }

    private void emprestar(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            Emprestimo e = emprestimoService.emprestar(req.getParameter("usuarioId"), req.getParameter("itemId"));
            redirecionar(req, resp, "/emprestimos", "\"" + e.getItem().getTitulo() + "\" emprestado para "
                    + e.getUsuario().getNome() + ". Devolver até " + e.getDataPrevistaFormatada() + ".");
        } catch (BibliotecaException e) {
            // captura tanto ValidacaoException quanto RegraNegocioException (polimorfismo nas exceções)
            req.setAttribute("erro", e.getMessage());
            mostrarFormulario(req, resp);
        }
    }

    private void devolver(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            Emprestimo e = emprestimoService.devolver(req.getParameter("id"), req.getParameter("data"));
            String msg = "Devolução registrada: \"" + e.getItem().getTitulo() + "\". ";
            msg += e.getMulta() > 0
                    ? String.format(new Locale("pt", "BR"), "Multa: R$ %.2f", e.getMulta())
                    : "Sem multa.";
            redirecionar(req, resp, "/emprestimos", msg);
        } catch (BibliotecaException e) {
            req.setAttribute("erro", e.getMessage());
            listar(req, resp);
        }
    }
}

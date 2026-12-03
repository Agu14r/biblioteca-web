package br.edu.biblioteca.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Superclasse abstrata dos nossos Servlets (HERANÇA também na camada web).
 * Concentra o código repetido: encaminhar para uma JSP e redirecionar
 * com mensagem de sucesso (padrão Post/Redirect/Get).
 */
public abstract class BaseServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final String MENSAGEM = "sucesso";

    /** Encaminha (forward) a requisição para uma JSP dentro de WEB-INF/views. */
    protected void exibir(HttpServletRequest req, HttpServletResponse resp, String view)
            throws ServletException, IOException {
        // a mensagem guardada antes do redirect passa da sessão para a requisição
        HttpSession sessao = req.getSession(false);
        if (sessao != null && sessao.getAttribute(MENSAGEM) != null) {
            req.setAttribute(MENSAGEM, sessao.getAttribute(MENSAGEM));
            sessao.removeAttribute(MENSAGEM);
        }
        req.getRequestDispatcher("/WEB-INF/views/" + view + ".jsp").forward(req, resp);
    }

    /** Depois de um POST bem-sucedido, redireciona para evitar reenvio do formulário. */
    protected void redirecionar(HttpServletRequest req, HttpServletResponse resp,
                                String caminho, String mensagem) throws IOException {
        req.getSession().setAttribute(MENSAGEM, mensagem);
        resp.sendRedirect(req.getContextPath() + caminho);
    }
}

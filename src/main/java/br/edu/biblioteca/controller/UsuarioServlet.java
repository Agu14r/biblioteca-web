package br.edu.biblioteca.controller;

import java.io.IOException;

import br.edu.biblioteca.exception.ValidacaoException;
import br.edu.biblioteca.model.Usuario;
import br.edu.biblioteca.service.UsuarioService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/** CONTROLADOR dos usuários (alunos e professores). */
@WebServlet("/usuarios")
public class UsuarioServlet extends BaseServlet {

    private static final long serialVersionUID = 1L;
    private final transient UsuarioService service = new UsuarioService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if ("novo".equals(req.getParameter("acao"))) {
            exibir(req, resp, "usuario-form");
        } else {
            req.setAttribute("usuarios", service.listar());
            exibir(req, resp, "usuarios");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            Usuario usuario = service.cadastrar(
                    req.getParameter("tipo"),
                    req.getParameter("nome"),
                    req.getParameter("email"),
                    req.getParameter("registro"),
                    req.getParameter("cidade"),
                    req.getParameter("uf"));
            redirecionar(req, resp, "/usuarios", usuario.getTipo() + " " + usuario.getNome() + " cadastrado(a)!");
        } catch (ValidacaoException e) {
            req.setAttribute("erro", e.getMessage());
            exibir(req, resp, "usuario-form");
        }
    }
}

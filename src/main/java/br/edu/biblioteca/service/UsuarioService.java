package br.edu.biblioteca.service;

import java.util.List;

import br.edu.biblioteca.exception.ValidacaoException;
import br.edu.biblioteca.model.Aluno;
import br.edu.biblioteca.model.Biblioteca;
import br.edu.biblioteca.model.Professor;
import br.edu.biblioteca.model.Usuario;
import br.edu.biblioteca.repository.BibliotecaRepositorio;

/** REGRAS DE NEGÓCIO dos usuários. */
public class UsuarioService {

    private final Biblioteca biblioteca = BibliotecaRepositorio.getBiblioteca();

    public List<Usuario> listar() {
        return biblioteca.getUsuarios();
    }

    public Usuario cadastrar(String tipo, String nomeTxt, String emailTxt, String registroTxt,
                             String cidadeTxt, String ufTxt) throws ValidacaoException {

        String nome = Validador.texto("Nome", nomeTxt, 3, 100);
        String email = Validador.email(emailTxt);
        String cidade = Validador.texto("Cidade", cidadeTxt, 2, 60);
        String uf = Validador.texto("UF", ufTxt, 2, 2).toUpperCase();
        if (!uf.matches("[A-Z]{2}")) {
            throw new ValidacaoException("UF deve ter 2 letras (ex.: SP).");
        }

        boolean emailRepetido = biblioteca.getUsuarios().stream()
                .anyMatch(u -> u.getEmail().equalsIgnoreCase(email));
        if (emailRepetido) {
            throw new ValidacaoException("Já existe um usuário com o e-mail " + email + ".");
        }

        if (tipo == null) {
            throw new ValidacaoException("Selecione o tipo de usuário.");
        }
        Usuario usuario = switch (tipo) {
            case "ALUNO" -> new Aluno(nome, email, cidade, uf,
                    Validador.texto("Matrícula", registroTxt, 4, 20));
            case "PROFESSOR" -> new Professor(nome, email, cidade, uf,
                    Validador.texto("SIAPE", registroTxt, 4, 20));
            default -> throw new ValidacaoException("Tipo de usuário inválido: " + tipo);
        };

        biblioteca.adicionarUsuario(usuario);
        return usuario;
    }
}

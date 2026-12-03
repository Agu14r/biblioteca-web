package br.edu.biblioteca.service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;

import br.edu.biblioteca.exception.ValidacaoException;

/**
 * Métodos reutilizáveis de validação dos dados que chegam dos formulários.
 * Todo parâmetro HTTP chega como String, então aqui convertemos e checamos.
 */
public final class Validador {

    private static final Pattern EMAIL = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");

    private Validador() {
    }

    public static String texto(String campo, String valor, int minimo, int maximo) throws ValidacaoException {
        if (valor == null || valor.isBlank()) {
            throw new ValidacaoException("O campo \"" + campo + "\" é obrigatório.");
        }
        String limpo = valor.trim();
        if (limpo.length() < minimo || limpo.length() > maximo) {
            throw new ValidacaoException("O campo \"" + campo + "\" deve ter entre "
                    + minimo + " e " + maximo + " caracteres.");
        }
        return limpo;
    }

    public static int inteiro(String campo, String valor, int minimo, int maximo) throws ValidacaoException {
        if (valor == null || valor.isBlank()) {
            throw new ValidacaoException("O campo \"" + campo + "\" é obrigatório.");
        }
        int numero;
        try {
            numero = Integer.parseInt(valor.trim());
        } catch (NumberFormatException e) {
            // converte uma exceção técnica em uma mensagem amigável
            throw new ValidacaoException("O campo \"" + campo + "\" deve ser um número inteiro.");
        }
        if (numero < minimo || numero > maximo) {
            throw new ValidacaoException("O campo \"" + campo + "\" deve estar entre "
                    + minimo + " e " + maximo + ".");
        }
        return numero;
    }

    public static String email(String valor) throws ValidacaoException {
        String limpo = texto("E-mail", valor, 5, 100);
        if (!EMAIL.matcher(limpo).matches()) {
            throw new ValidacaoException("Informe um e-mail válido (ex.: nome@dominio.com).");
        }
        return limpo.toLowerCase();
    }

    public static LocalDate data(String campo, String valor) throws ValidacaoException {
        if (valor == null || valor.isBlank()) {
            throw new ValidacaoException("O campo \"" + campo + "\" é obrigatório.");
        }
        try {
            return LocalDate.parse(valor.trim()); // formato do <input type="date">: aaaa-mm-dd
        } catch (DateTimeParseException e) {
            throw new ValidacaoException("O campo \"" + campo + "\" tem uma data inválida.");
        }
    }
}

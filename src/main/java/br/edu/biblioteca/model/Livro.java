package br.edu.biblioteca.model;

/**
 * HERANÇA: Livro "é um" ItemAcervo.
 * Multa: R$ 1,00 por dia de atraso.
 */
public class Livro extends ItemAcervo {

    private static final long serialVersionUID = 1L;
    private static final double MULTA_DIARIA = 1.00;

    private String autor;

    public Livro() {
    }

    public Livro(String titulo, int ano, String autor) {
        super(titulo, ano);
        this.autor = autor;
    }

    @Override
    public String getTipo() {
        return "Livro";
    }

    @Override
    public String getDetalhes() {
        return "Autor: " + autor;
    }

    @Override
    public double calcularMulta(long diasAtraso) {
        return diasAtraso > 0 ? diasAtraso * MULTA_DIARIA : 0;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }
}

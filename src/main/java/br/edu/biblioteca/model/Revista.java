package br.edu.biblioteca.model;

/**
 * HERANÇA: Revista "é um" ItemAcervo.
 * Multa: R$ 0,50 por dia de atraso (mais barata que livro).
 */
public class Revista extends ItemAcervo {

    private static final long serialVersionUID = 1L;
    private static final double MULTA_DIARIA = 0.50;

    private int edicao;

    public Revista() {
    }

    public Revista(String titulo, int ano, int edicao) {
        super(titulo, ano);
        this.edicao = edicao;
    }

    @Override
    public String getTipo() {
        return "Revista";
    }

    @Override
    public String getDetalhes() {
        return "Edição nº " + edicao;
    }

    @Override
    public double calcularMulta(long diasAtraso) {
        return diasAtraso > 0 ? diasAtraso * MULTA_DIARIA : 0;
    }

    public int getEdicao() {
        return edicao;
    }

    public void setEdicao(int edicao) {
        this.edicao = edicao;
    }
}

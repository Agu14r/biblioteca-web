package br.edu.biblioteca.model;

/**
 * HERANÇA: Dvd "é um" ItemAcervo.
 * Multa: taxa fixa de R$ 5,00 + R$ 2,00 por dia de atraso.
 */
public class Dvd extends ItemAcervo {

    private static final long serialVersionUID = 1L;
    private static final double MULTA_DIARIA = 2.00;
    private static final double TAXA_FIXA = 5.00;

    private int duracaoMinutos;

    public Dvd() {
    }

    public Dvd(String titulo, int ano, int duracaoMinutos) {
        super(titulo, ano);
        this.duracaoMinutos = duracaoMinutos;
    }

    @Override
    public String getTipo() {
        return "DVD";
    }

    @Override
    public String getDetalhes() {
        return "Duração: " + duracaoMinutos + " min";
    }

    @Override
    public double calcularMulta(long diasAtraso) {
        return diasAtraso > 0 ? TAXA_FIXA + diasAtraso * MULTA_DIARIA : 0;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }

    public void setDuracaoMinutos(int duracaoMinutos) {
        this.duracaoMinutos = duracaoMinutos;
    }
}

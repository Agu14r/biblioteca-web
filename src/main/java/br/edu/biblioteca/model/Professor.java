package br.edu.biblioteca.model;

/**
 * HERANÇA: Professor é um Usuario. Prazo de 15 dias, até 5 itens
 * e 50% de desconto na multa (sobrescreve aplicarDesconto).
 */
public class Professor extends Usuario {

    private static final long serialVersionUID = 1L;

    private String siape;

    public Professor() {
    }

    public Professor(String nome, String email, String cidade, String uf, String siape) {
        super(nome, email, cidade, uf);
        this.siape = siape;
    }

    @Override
    public String getTipo() {
        return "Professor";
    }

    @Override
    public int getPrazoDias() {
        return 15;
    }

    @Override
    public int getLimiteEmprestimos() {
        return 5;
    }

    @Override
    public double aplicarDesconto(double multa) {
        return multa * 0.5;
    }

    public String getSiape() {
        return siape;
    }

    public void setSiape(String siape) {
        this.siape = siape;
    }
}

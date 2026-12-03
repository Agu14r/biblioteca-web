package br.edu.biblioteca.model;

import java.io.Serializable;

import br.edu.biblioteca.exception.RegraNegocioException;

/**
 * CLASSE ABSTRATA: representa qualquer item do acervo, mas não pode ser
 * instanciada diretamente (não existe "um item genérico" na estante).
 * Implementa a interface Emprestavel e deixa para as subclasses
 * (Livro, Revista, Dvd) o cálculo da multa — é aqui que nasce o POLIMORFISMO.
 *
 * Também segue o padrão JavaBean: atributos privados (ENCAPSULAMENTO),
 * getters/setters públicos, construtor sem argumentos e Serializable.
 */
public abstract class ItemAcervo implements Emprestavel, Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String titulo;
    private int ano;
    private boolean disponivel = true;

    protected ItemAcervo() {
    }

    protected ItemAcervo(String titulo, int ano) {
        this.titulo = titulo;
        this.ano = ano;
    }

    // ---------- Métodos abstratos: cada subclasse implementa do seu jeito ----------

    /** Nome do tipo exibido na tela (Livro, Revista, DVD). */
    public abstract String getTipo();

    /** Informação específica de cada tipo (autor, edição, duração...). */
    public abstract String getDetalhes();

    /** Multa por atraso: regra diferente para cada tipo de item. */
    public abstract double calcularMulta(long diasAtraso);

    // ---------- Implementação da interface Emprestavel ----------

    @Override
    public boolean isDisponivel() {
        return disponivel;
    }

    @Override
    public void emprestar() throws RegraNegocioException {
        if (!disponivel) {
            throw new RegraNegocioException("O item \"" + titulo + "\" já está emprestado.");
        }
        disponivel = false;
    }

    @Override
    public void devolver() {
        disponivel = true;
    }

    // ---------- Getters e setters (encapsulamento) ----------

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public String toString() {
        return getTipo() + ": " + titulo + " (" + ano + ")";
    }
}

package br.edu.biblioteca.model;

import java.io.Serializable;

/**
 * Parte de uma COMPOSIÇÃO com Usuario: o endereço é criado dentro do
 * construtor do usuário e não existe sozinho no sistema.
 */
public class Endereco implements Serializable {

    private static final long serialVersionUID = 1L;

    private String cidade;
    private String uf;

    public Endereco() {
    }

    public Endereco(String cidade, String uf) {
        this.cidade = cidade;
        this.uf = uf;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    @Override
    public String toString() {
        return cidade + "/" + uf;
    }
}

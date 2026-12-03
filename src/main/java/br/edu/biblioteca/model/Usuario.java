package br.edu.biblioteca.model;

import java.io.Serializable;

/**
 * CLASSE ABSTRATA para os usuários da biblioteca.
 * Aluno e Professor herdam daqui e definem regras próprias
 * (prazo, limite de empréstimos e desconto na multa) — POLIMORFISMO.
 *
 * COMPOSIÇÃO: o Endereco é criado aqui dentro, junto com o usuário,
 * e "morre" junto com ele.
 */
public abstract class Usuario implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String nome;
    private String email;
    private final Endereco endereco;

    protected Usuario() {
        this.endereco = new Endereco();
    }

    protected Usuario(String nome, String email, String cidade, String uf) {
        this.nome = nome;
        this.email = email;
        this.endereco = new Endereco(cidade, uf); // composição
    }

    public abstract String getTipo();

    /** Quantos dias o usuário pode ficar com o item. */
    public abstract int getPrazoDias();

    /** Quantos itens o usuário pode ter emprestados ao mesmo tempo. */
    public abstract int getLimiteEmprestimos();

    /** Por padrão não há desconto; subclasses podem sobrescrever. */
    public double aplicarDesconto(double multa) {
        return multa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Endereco getEndereco() {
        return endereco;
    }
}

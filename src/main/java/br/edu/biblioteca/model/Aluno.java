package br.edu.biblioteca.model;

/** HERANÇA: Aluno é um Usuario. Prazo de 7 dias e até 2 itens. */
public class Aluno extends Usuario {

    private static final long serialVersionUID = 1L;

    private String matricula;

    public Aluno() {
    }

    public Aluno(String nome, String email, String cidade, String uf, String matricula) {
        super(nome, email, cidade, uf);
        this.matricula = matricula;
    }

    @Override
    public String getTipo() {
        return "Aluno";
    }

    @Override
    public int getPrazoDias() {
        return 7;
    }

    @Override
    public int getLimiteEmprestimos() {
        return 2;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
}

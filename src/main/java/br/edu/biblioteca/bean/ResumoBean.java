package br.edu.biblioteca.bean;

import java.io.Serializable;

import br.edu.biblioteca.model.Biblioteca;
import br.edu.biblioteca.model.Emprestimo;
import br.edu.biblioteca.model.ItemAcervo;
import br.edu.biblioteca.repository.BibliotecaRepositorio;

/**
 * JAVABEAN usado diretamente na página inicial com
 * <jsp:useBean> e <jsp:getProperty>.
 *
 * Regras de um JavaBean: classe pública, construtor público sem argumentos,
 * propriedades acessadas por getters/setters e implementa Serializable.
 */
public class ResumoBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nomeBiblioteca;
    private int totalItens;
    private long itensDisponiveis;
    private int totalUsuarios;
    private long emprestimosAtivos;
    private long emprestimosAtrasados;

    public ResumoBean() {
        Biblioteca b = BibliotecaRepositorio.getBiblioteca();
        this.nomeBiblioteca = b.getNome();
        this.totalItens = b.getItens().size();
        this.itensDisponiveis = b.getItens().stream().filter(ItemAcervo::isDisponivel).count();
        this.totalUsuarios = b.getUsuarios().size();
        this.emprestimosAtivos = b.getEmprestimos().stream().filter(Emprestimo::isAtivo).count();
        this.emprestimosAtrasados = b.getEmprestimos().stream().filter(Emprestimo::isAtrasado).count();
    }

    public String getNomeBiblioteca() {
        return nomeBiblioteca;
    }

    public void setNomeBiblioteca(String nomeBiblioteca) {
        this.nomeBiblioteca = nomeBiblioteca;
    }

    public int getTotalItens() {
        return totalItens;
    }

    public void setTotalItens(int totalItens) {
        this.totalItens = totalItens;
    }

    public long getItensDisponiveis() {
        return itensDisponiveis;
    }

    public void setItensDisponiveis(long itensDisponiveis) {
        this.itensDisponiveis = itensDisponiveis;
    }

    public int getTotalUsuarios() {
        return totalUsuarios;
    }

    public void setTotalUsuarios(int totalUsuarios) {
        this.totalUsuarios = totalUsuarios;
    }

    public long getEmprestimosAtivos() {
        return emprestimosAtivos;
    }

    public void setEmprestimosAtivos(long emprestimosAtivos) {
        this.emprestimosAtivos = emprestimosAtivos;
    }

    public long getEmprestimosAtrasados() {
        return emprestimosAtrasados;
    }

    public void setEmprestimosAtrasados(long emprestimosAtrasados) {
        this.emprestimosAtrasados = emprestimosAtrasados;
    }
}

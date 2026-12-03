package br.edu.biblioteca.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * ASSOCIAÇÃO: um empréstimo liga um Usuario a um ItemAcervo.
 * Os dois existem independentemente do empréstimo.
 */
public class Emprestimo implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private int id;
    private Usuario usuario;
    private ItemAcervo item;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevista;
    private LocalDate dataDevolucao;
    private double multa;

    public Emprestimo() {
    }

    public Emprestimo(Usuario usuario, ItemAcervo item, LocalDate dataEmprestimo) {
        this.usuario = usuario;
        this.item = item;
        this.dataEmprestimo = dataEmprestimo;
        // o prazo depende do TIPO de usuário (polimorfismo)
        this.dataPrevista = dataEmprestimo.plusDays(usuario.getPrazoDias());
    }

    /** Dias de atraso em relação a uma data (0 se estiver no prazo). */
    public long calcularDiasAtraso(LocalDate referencia) {
        long dias = ChronoUnit.DAYS.between(dataPrevista, referencia);
        return Math.max(dias, 0);
    }

    /**
     * Registra a devolução. Aqui o POLIMORFISMO aparece duas vezes:
     * item.calcularMulta(...) roda a versão de Livro, Revista ou Dvd, e
     * usuario.aplicarDesconto(...) roda a versão de Aluno ou Professor.
     */
    public void registrarDevolucao(LocalDate data) {
        long diasAtraso = calcularDiasAtraso(data);
        double multaItem = item.calcularMulta(diasAtraso);
        this.multa = usuario.aplicarDesconto(multaItem);
        this.dataDevolucao = data;
        item.devolver();
    }

    public boolean isAtivo() {
        return dataDevolucao == null;
    }

    public boolean isAtrasado() {
        return isAtivo() && LocalDate.now().isAfter(dataPrevista);
    }

    // ---------- Getters de exibição (usados nas JSPs via EL) ----------

    public String getDataEmprestimoFormatada() {
        return dataEmprestimo.format(FORMATO);
    }

    public String getDataPrevistaFormatada() {
        return dataPrevista.format(FORMATO);
    }

    public String getDataDevolucaoFormatada() {
        return dataDevolucao == null ? "-" : dataDevolucao.format(FORMATO);
    }

    // ---------- Getters e setters ----------

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public ItemAcervo getItem() {
        return item;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataPrevista() {
        return dataPrevista;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public double getMulta() {
        return multa;
    }
}

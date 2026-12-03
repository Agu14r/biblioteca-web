package br.edu.biblioteca.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * AGREGAÇÃO: a Biblioteca "tem" itens, usuários e empréstimos, mas esses
 * objetos não dependem dela para existir (são criados fora e adicionados aqui).
 *
 * Os métodos são synchronized porque um servidor web atende várias
 * requisições ao mesmo tempo (várias threads acessando as mesmas listas).
 */
public class Biblioteca {

    private final String nome;
    private final List<ItemAcervo> itens = new ArrayList<>();
    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Emprestimo> emprestimos = new ArrayList<>();

    private int proximoIdItem = 1;
    private int proximoIdUsuario = 1;
    private int proximoIdEmprestimo = 1;

    public Biblioteca(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    // ---------- Itens ----------

    public synchronized void adicionarItem(ItemAcervo item) {
        item.setId(proximoIdItem++);
        itens.add(item);
    }

    public synchronized boolean removerItem(int id) {
        return itens.removeIf(i -> i.getId() == id);
    }

    public synchronized Optional<ItemAcervo> buscarItem(int id) {
        return itens.stream().filter(i -> i.getId() == id).findFirst();
    }

    public synchronized List<ItemAcervo> getItens() {
        return Collections.unmodifiableList(new ArrayList<>(itens));
    }

    // ---------- Usuários ----------

    public synchronized void adicionarUsuario(Usuario usuario) {
        usuario.setId(proximoIdUsuario++);
        usuarios.add(usuario);
    }

    public synchronized Optional<Usuario> buscarUsuario(int id) {
        return usuarios.stream().filter(u -> u.getId() == id).findFirst();
    }

    public synchronized List<Usuario> getUsuarios() {
        return Collections.unmodifiableList(new ArrayList<>(usuarios));
    }

    // ---------- Empréstimos ----------

    public synchronized void adicionarEmprestimo(Emprestimo emprestimo) {
        emprestimo.setId(proximoIdEmprestimo++);
        emprestimos.add(emprestimo);
    }

    public synchronized Optional<Emprestimo> buscarEmprestimo(int id) {
        return emprestimos.stream().filter(e -> e.getId() == id).findFirst();
    }

    public synchronized List<Emprestimo> getEmprestimos() {
        return Collections.unmodifiableList(new ArrayList<>(emprestimos));
    }
}

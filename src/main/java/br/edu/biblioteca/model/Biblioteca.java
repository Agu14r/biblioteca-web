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

    private int proximoIdItem = 1;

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
}

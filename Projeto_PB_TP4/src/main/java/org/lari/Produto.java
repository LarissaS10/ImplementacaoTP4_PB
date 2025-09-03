package org.lari;
import org.lari.Model.Model;
import java.util.List;

public class Produto extends Model {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public String toString() {
        return " Produto: " + nome + "\n Preço: " + preco + "\n Quantidade: " + quantidade + "\n";
    }

    @Override
    public void save() {

    }

    @Override
    public void update(Long id, Object obj) {

    }

    @Override
    public boolean delete(Long id) {
        return false;
    }

    @Override
    public Object find(Long id) {
        return null;
    }

    @Override
    public List<Object> list() {
        return List.of();
    }

    @Override
    public List<Object> list(String field, String filter, boolean exact) {
        return List.of();
    }
}


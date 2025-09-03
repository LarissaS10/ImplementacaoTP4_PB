package org.lari;
import org.lari.Model.Model;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Pedido extends Model {
    private Cliente cliente;
    private List<Produto> produtos = new ArrayList<>();
    private Endereco enderecoEntrega;
    private Pagamento pagamento;
    private String status;
    private LocalDateTime dataHora;

    public Pedido(Cliente cliente, Endereco enderecoEntrega) {
        this.cliente = cliente;
        this.enderecoEntrega = enderecoEntrega;
        this.status = "Aberto";
        this.dataHora = LocalDateTime.now();
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public void confirmarPedido() {
        this.status = "Confirmado";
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

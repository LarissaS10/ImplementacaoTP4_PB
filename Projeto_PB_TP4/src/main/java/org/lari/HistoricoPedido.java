package org.lari;
import org.lari.Model.Model;
import java.util.ArrayList;
import java.util.List;

public class HistoricoPedido extends Model {
    private Cliente cliente;
    private List<Pedido> pedidos = new ArrayList<>();

    public HistoricoPedido(Cliente cliente) {
        this.cliente = cliente;
    }

    public void adicionarPedido(Pedido pedido) {
        pedidos.add(pedido);
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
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

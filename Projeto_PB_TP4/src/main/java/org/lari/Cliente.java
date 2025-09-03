package org.lari;
import org.lari.Model.Model;
import java.util.ArrayList;
import java.util.List;

public class Cliente extends Model {
    private String nome;
    private String email;
    private String senha;
    private List<Endereco> enderecos = new ArrayList<>();
    private List<CartaoCredito> cartoesCredito = new ArrayList<>();
    private List<Pedido> pedidos = new ArrayList<>();

    public Cliente(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    public Pedido realizarPedido(Endereco endereco) {
        Pedido pedido = new Pedido(this, endereco);
        pedidos.add(pedido);
        return pedido;
    }

    public String getNome() {
        return nome;
    }

    public String toString() {
        return "\n Nome: " + nome + "\n E-mail: " +  email + "\n Senha: " + senha ;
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
package org.lari;
import org.lari.Model.Model;
import java.util.List;

public class CartaoCredito extends Model {
    private String numero;
    private String validade;
    private String cvv;

    public CartaoCredito(String numero, String validade, String cvv) {
        this.numero = numero;
        this.validade = validade;
        this.cvv = cvv;
    }

    public String toString() {
        return numero + "," + validade + "," + cvv;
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

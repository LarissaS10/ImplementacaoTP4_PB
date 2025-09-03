package org.lari;
import org.lari.Model.Model;
import java.util.List;

public class SistemaPagamento extends Model {
    public boolean autenticarTransacao(Pagamento pagamento) {
        return pagamento.getStatus().equals("Pendente");
    }

    public boolean validarTransacao(Pagamento pagamento) {
        pagamento.setStatus("Aprovado");
        return true;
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

package org.lari;
import org.lari.Model.Model;
import java.time.LocalDateTime;
import java.util.List;

public class Pagamento extends Model {
    private String tipo;
    private String status;
    private LocalDateTime dataHora;

    public Pagamento(String tipo) {
        this.tipo = tipo;
        this.status = "Pendente";
        this.dataHora = LocalDateTime.now();
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTipo() {
        return tipo;
    }

    public String getStatus() {
        return status;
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

package org.lari;
import org.lari.Model.Model;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Notificacao extends Model {
    private String mensagem;
    private Pedido pedido;
    private LocalDateTime dataHora;

    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public Notificacao(String mensagem, Pedido pedido) {
        this.mensagem = mensagem;
        this.pedido = pedido;
        this.dataHora = LocalDateTime.now();
    }

    public String toString() {
        return "Notificação: " + mensagem + " - Data: " + dataHora.format(formato);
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

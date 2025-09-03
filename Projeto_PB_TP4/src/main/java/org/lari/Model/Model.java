package org.lari.Model;
import java.time.LocalDateTime;
import java.util.List;

public abstract class Model {
    protected Long id;
    protected LocalDateTime createdAt;
    protected LocalDateTime updatedAt;

    public abstract void save();
    public abstract void update(Long id, Object obj);
    public abstract boolean delete(Long id);
    public abstract Object find(Long id);
    public abstract List<Object> list();
    public abstract List<Object> list(String field, String filter, boolean exact);
}

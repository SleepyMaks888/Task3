package repositories;

import base.BaseEntity;
import java.util.List;

public interface RepositoryInterface<T extends BaseEntity> {
    void create(T entity);
    T getById(int id);
    List<T> getAll();
    void update(T entity);
    void delete(int id);
}
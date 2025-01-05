package cz.cvut.fel.ear.helpdesk.dao;

import java.util.List;
import java.util.Optional;

public interface GenericDao<T> {
    Optional<T> find(Long id);

    List<T> findAll();

    void persist(T entity);

    void persist(List<T> entities);

    T update(T entity);

    void remove(T entity);

    boolean exists(Long id);
}

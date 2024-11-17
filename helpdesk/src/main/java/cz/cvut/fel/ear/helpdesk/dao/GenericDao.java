package cz.cvut.fel.ear.helpdesk.dao;

import java.util.List;
import java.util.Set;

public interface GenericDao<T> {
    T find(Integer id);

    List<T> findAll();

    void persist(T entity);

    void persist(List<T> entities);

    T update(T entity);

    void remove(T entity);

    boolean exists(Integer id);
}

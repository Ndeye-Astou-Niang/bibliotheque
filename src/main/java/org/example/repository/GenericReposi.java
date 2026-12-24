package org.example.repository;

import java.util.List;

public interface GenericReposi <T,ID>{
    void Save(T entity);
    void delite(T entity) ;
    void update (T entity);
    T findbyId(Long id);
    List<T> findAll();
}

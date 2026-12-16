package com.jorjanie.gastos.reposritory;

import com.jorjanie.gastos.exceptions.GastoException;

import java.util.List;
import java.util.Optional;

public interface Repository<T, ID> {
    void add(T entity);
    Optional<T> findByID(ID id);
    void update(ID oldIdEntity, T entity) throws GastoException;
    List<T> getAll();
    T remove(ID id) throws GastoException;
}

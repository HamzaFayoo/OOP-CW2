package com.ticketing.repository;

import java.util.List;
import java.util.Optional;

public interface CrudStore<T, ID> {
    T save(T item);
    Optional<T> findById(ID id);
    List<T> findAll();
    void deleteById(ID id);
}
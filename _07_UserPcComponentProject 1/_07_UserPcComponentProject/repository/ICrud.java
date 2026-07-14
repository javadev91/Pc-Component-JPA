package com.barisd._07_UserPcComponentProject.repository;

import java.util.List;
import java.util.Optional;

public interface ICrud<T,ID> {
    T save(T entity);

    Iterable<T> saveAll(Iterable<T> entities);

    boolean deleteById(ID id);

    T update(T entity);

    Optional<T> findById(ID id);

    List<T> findAll();

    boolean existsById(ID id);
}
package com.barisd._07_UserPcComponentProject.service;

import com.barisd._07_UserPcComponentProject.repository.ICrud;

import java.util.List;
import java.util.Optional;

public abstract class BaseService<T, ID> {
    private final ICrud<T, ID> repository;

    public BaseService(ICrud<T, ID> repository) {
        this.repository = repository;
    }

    public T save(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entity cannot be null");
        }
        return repository.save(entity);
    }

    public Iterable<T> saveAll(Iterable<T> entities) {
        if (entities == null) {
            throw new IllegalArgumentException("Entities cannot be null");
        }
        return repository.saveAll(entities);
    }

    public boolean deleteById(ID id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        return repository.deleteById(id);
    }

    public T update(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entity cannot be null");
        }
        return repository.update(entity);
    }

    public Optional<T> findById(ID id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        return repository.findById(id);
    }

    public List<T> findAll() {
        return repository.findAll();
    }

    public boolean existsById(ID id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        return repository.existsById(id);
    }
}

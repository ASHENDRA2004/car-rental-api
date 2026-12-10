package com.ashendra.carrental.repository;

import com.ashendra.carrental.model.Identifiable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public abstract class InMemoryCrudStore<T extends Identifiable> implements CrudStore<T, Long> {

    private final Map<Long, T> store = new LinkedHashMap<>();
    private long lastId = 0;

    @Override
    public List<T> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<T> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public T save(T entity) {
        if (entity.getId() == null) {
            entity.setId(++lastId);
        } else {
            lastId = Math.max(lastId, entity.getId());
        }
        store.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public void deleteById(Long id) {
        store.remove(id);
    }

    @Override
    public boolean existsById(Long id) {
        return store.containsKey(id);
    }
}
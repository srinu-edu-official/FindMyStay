package com.mystay.findmystay.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

import com.mystay.findmystay.model.Property;

@Repository
public class InMemoryPropertyRepository implements PropertyRepository {

    private final Map<Long, Property> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Property save(Property property) {
        if (property.getId() == null) {
            property.setId(idGenerator.getAndIncrement());
        }
        store.put(property.getId(), property);
        return property;
    }

    @Override
    public Optional<Property> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Property> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void deleteById(Long id) {
        store.remove(id);
    }
}

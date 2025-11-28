package com.mystay.findmystay.repository;

import java.util.List;
import java.util.Optional;

import com.mystay.findmystay.model.Property;

public interface PropertyRepository {

    Property save(Property property);

    Optional<Property> findById(Long id);

    List<Property> findAll();

    void deleteById(Long id);
}

package com.vladislav.rental.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

import com.vladislav.rental.entity.Property;

@Repository
public class PropertyRepository {
    private final List<Property> properties = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    public PropertyRepository() {
        properties.add(new Property(counter.getAndIncrement(), 
            "Квартира в центре", "ул. Примерная, 1", 35000.0, 65.5, 2, true));
        properties.add(new Property(counter.getAndIncrement(), 
            "Студия", "ул. Тестовая, 15", 25000.0, 35.0, 1, true));
    }

    public List<Property> findAll() {
        return new ArrayList<>(properties);
    }

    public Property findById(Long id) {
        return properties.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Property save(Property property) {
        if (property.getId() == null) {
            property.setId(counter.getAndIncrement());
            properties.add(property);
        } else {
            for (int i = 0; i < properties.size(); i++) {
                if (properties.get(i).getId().equals(property.getId())) {
                    properties.set(i, property);
                    break;
                }
            }
        }
        return property;
    }

    public void deleteById(Long id) {
        properties.removeIf(p -> p.getId().equals(id));
    }

    public boolean existsById(Long id) {
        return properties.stream().anyMatch(p -> p.getId().equals(id));
    }
}
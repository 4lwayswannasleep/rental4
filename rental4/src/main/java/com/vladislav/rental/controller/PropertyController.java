package com.vladislav.rental.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vladislav.rental.entity.Property;
import com.vladislav.rental.repository.PropertyRepository;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/properties")
@Tag(name = "Properties API", description = "API для управления объектами недвижимости")
public class PropertyController {
    
    @Autowired
    private PropertyRepository propertyRepository;
    
    @GetMapping
    @Operation(summary = "Получить все объекты недвижимости")
    public ResponseEntity<List<Property>> getAllProperties() {
        List<Property> properties = propertyRepository.findAll();
        return ResponseEntity.ok(properties);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Получить объект недвижимости по ID")
    public ResponseEntity<Property> getPropertyById(@PathVariable Long id) {
        Property property = propertyRepository.findById(id);
        if (property == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(property);
    }
    
    @GetMapping("/available")
    @Operation(summary = "Получить только доступные объекты недвижимости")
    public ResponseEntity<List<Property>> getAvailableProperties() {
        List<Property> availableProperties = propertyRepository.findAll().stream()
                .filter(Property::getAvailable)
                .collect(Collectors.toList());
        return ResponseEntity.ok(availableProperties);
    }
    
@PostMapping
@Operation(summary = "Создать новый объект недвижимости")
public ResponseEntity<Property> createProperty(@RequestBody Property property) {
    Property savedProperty = propertyRepository.save(property);
    return ResponseEntity.status(HttpStatus.CREATED).body(savedProperty);
}
    
    @PutMapping("/{id}")
    @Operation(summary = "Обновить объект недвижимости")
    public ResponseEntity<Property> updateProperty(@PathVariable Long id, @RequestBody Property propertyDetails) {
        Property existingProperty = propertyRepository.findById(id);
        if (existingProperty == null) {
            return ResponseEntity.notFound().build();
        }
        
        existingProperty.setTitle(propertyDetails.getTitle());
        existingProperty.setAddress(propertyDetails.getAddress());
        existingProperty.setPrice(propertyDetails.getPrice());
        existingProperty.setArea(propertyDetails.getArea());
        existingProperty.setRooms(propertyDetails.getRooms());
        existingProperty.setAvailable(propertyDetails.getAvailable());
        
        Property updatedProperty = propertyRepository.save(existingProperty);
        return ResponseEntity.ok(updatedProperty);
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить объект недвижимости")
    public ResponseEntity<Void> deleteProperty(@PathVariable Long id) {
        if (!propertyRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        propertyRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
package com.mystay.findmystay.controller;

import com.mystay.findmystay.dto.PropertySearchRequest;
import com.mystay.findmystay.model.Property;
import com.mystay.findmystay.service.PropertyService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/properties")
@CrossOrigin(origins = "*") // allows frontend to access APIs
public class PropertyController {

    private final PropertyService propertyService;

    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    // GET ALL PROPERTIES
    @GetMapping
    public List<Property> getAll() {
        return propertyService.findAll();
    }

    // SEARCH PROPERTIES
    @PostMapping("/search")
    public List<Property> search(@RequestBody PropertySearchRequest request) {
        return propertyService.search(request);
    }

    // ADD NEW PROPERTY
    @PostMapping
    public Property create(@RequestBody Property property) {
        return propertyService.create(property);
    }

    // DELETE PROPERTY
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        propertyService.delete(id);
    }
}

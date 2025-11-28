package com.mystay.findmystay.service;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.mystay.findmystay.dto.PropertySearchRequest;
import com.mystay.findmystay.model.Property;
import com.mystay.findmystay.model.PropertyType;
import com.mystay.findmystay.repository.PropertyRepository;

import jakarta.annotation.PostConstruct;

@Service
public class PropertyService {

    private final PropertyRepository propertyRepository;

    public PropertyService(PropertyRepository propertyRepository) {
        this.propertyRepository = propertyRepository;
    }

    public List<Property> search(PropertySearchRequest request) {
        String location = request.getLocation();
        Double minRent = request.getMinRent();
        Double maxRent = request.getMaxRent();
        PropertyType type = request.getType();

        return propertyRepository.findAll()
                .stream()
                .filter(p -> location == null ||
                        p.getLocation().toLowerCase(Locale.ROOT)
                                .contains(location.toLowerCase(Locale.ROOT)))
                .filter(p -> minRent == null || p.getMonthlyRent() >= minRent)
                .filter(p -> maxRent == null || p.getMonthlyRent() <= maxRent)
                .filter(p -> type == null || p.getType() == type)
                .collect(Collectors.toList());
    }

    public List<Property> findAll() {
        return propertyRepository.findAll();
    }

    public Property create(Property property) {
        return propertyRepository.save(property);
    }

    public void delete(Long id) {
        propertyRepository.deleteById(id);
    }

    @PostConstruct
    public void loadSampleData() {
        propertyRepository.save(
                new Property(
                        null,
                        "Cozy 2BHK near City Center",
                        "Bangalore - Whitefield",
                        PropertyType.HOME,
                        25000,
                        Arrays.asList("WiFi", "Parking", "Balcony"),
                        1L
                )
        );

        propertyRepository.save(
                new Property(
                        null,
                        "PG for Girls - Food Included",
                        "Chennai - T. Nagar",
                        PropertyType.PG,
                        9000,
                        Arrays.asList("Food", "WiFi", "Laundry"),
                        2L
                )
        );

        propertyRepository.save(
                new Property(
                        null,
                        "Shared Hostel Room",
                        "Hyderabad - Hitech City",
                        PropertyType.HOSTEL,
                        7000,
                        Arrays.asList("WiFi", "Common Kitchen"),
                        3L
                )
        );
    }
}

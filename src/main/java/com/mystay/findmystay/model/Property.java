package com.mystay.findmystay.model;

import java.util.List;

public class Property {
    private Long id;
    private String title;
    private String location;
    private PropertyType type;
    private double monthlyRent;
    private List<String> amenities;
    private Long ownerId;

    public Property() {}

    public Property(Long id, String title, String location, PropertyType type,
                    double monthlyRent, List<String> amenities, Long ownerId) {
        this.id = id;
        this.title = title;
        this.location = location;
        this.type = type;
        this.monthlyRent = monthlyRent;
        this.amenities = amenities;
        this.ownerId = ownerId;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getLocation() { return location; }
    public PropertyType getType() { return type; }
    public double getMonthlyRent() { return monthlyRent; }
    public List<String> getAmenities() { return amenities; }
    public Long getOwnerId() { return ownerId; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setLocation(String location) { this.location = location; }
    public void setType(PropertyType type) { this.type = type; }
    public void setMonthlyRent(double monthlyRent) { this.monthlyRent = monthlyRent; }
    public void setAmenities(List<String> amenities) { this.amenities = amenities; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
}

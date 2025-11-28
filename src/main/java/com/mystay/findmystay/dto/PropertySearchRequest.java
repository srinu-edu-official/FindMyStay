package com.mystay.findmystay.dto;

import com.mystay.findmystay.model.PropertyType;

public class PropertySearchRequest {

    private String location;
    private Double minRent;
    private Double maxRent;
    private PropertyType type;

    public PropertySearchRequest() {}

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public Double getMinRent() { return minRent; }
    public void setMinRent(Double minRent) { this.minRent = minRent; }

    public Double getMaxRent() { return maxRent; }
    public void setMaxRent(Double maxRent) { this.maxRent = maxRent; }

    public PropertyType getType() { return type; }
    public void setType(PropertyType type) { this.type = type; }
}

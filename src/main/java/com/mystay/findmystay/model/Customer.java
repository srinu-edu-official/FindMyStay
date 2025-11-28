package com.mystay.findmystay.model;

public class Customer extends User {

    private String preferredLocation;

    public Customer(Long id, String name, String email, String phone, String preferredLocation) {
        super(id, name, email, phone);
        this.preferredLocation = preferredLocation;
    }

    public String getPreferredLocation() { return preferredLocation; }
    public void setPreferredLocation(String preferredLocation) { this.preferredLocation = preferredLocation; }
}

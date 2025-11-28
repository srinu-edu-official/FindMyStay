package com.mystay.findmystay.model;

public class Owner extends User {

    private String gstNumber;

    public Owner(Long id, String name, String email, String phone, String gstNumber) {
        super(id, name, email, phone);
        this.gstNumber = gstNumber;
    }

    public String getGstNumber() { return gstNumber; }
    public void setGstNumber(String gstNumber) { this.gstNumber = gstNumber; }
}

package com.alexkielkucki.models;

import java.util.UUID;

public class Customer {
    private UUID id;
    private String name;
    private String address;
    private String phoneNumber;
    public Customer(String name, String address, String phoneNumber) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}

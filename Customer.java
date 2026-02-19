package com.codegnan.web.model;

public class Customer {

    private int id;
    private String name;
    private String address;

    // Constructor
    public Customer(int id, String name, String address) {

        this.id = id;
        this.name = name;
        this.address = address;
    }

    // Getter & Setter for ID
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Getter & Setter for Name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter & Setter for Address
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Display Output
    @Override
    public String toString() {
        return "Customer [id=" + id + ", name=" + name + ", address=" + address + "]";
    }
}
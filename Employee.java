package com.example.DependencyEx;

public class Employee {
    private int id;
    private String name;
    private Address address;

    public Employee(int id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    @Override
    public String toString() {
        return "Employee ID: " + id + ", Name: " + name + ", Address: " + address;
    }
}

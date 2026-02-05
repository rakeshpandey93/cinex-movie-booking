package com.cinex.cinex.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Theatre {

    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String city;

    // Constructors
    public Theatre() {}

    public Theatre(String name, String city) {
        this.name = name;
        this.city = city;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
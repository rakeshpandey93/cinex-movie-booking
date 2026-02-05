package com.cinex.cinex.dto;

public class TheatreResponse {

    private Long id;
    private String name;
    private String city;

    public TheatreResponse(Long id, String name, String city) {
        this.id = id;
        this.name = name;
        this.city = city;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }
}
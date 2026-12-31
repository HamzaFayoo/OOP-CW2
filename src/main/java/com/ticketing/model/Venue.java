package com.ticketing.model;

public class Venue {

    private Long id;
    private String name;
    private int capacity;

    public Venue(String name, int capacity) {
        setName(name);
        setCapacity(capacity);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank");
        }
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be above 0");
        }
        this.capacity = capacity;
    }
}
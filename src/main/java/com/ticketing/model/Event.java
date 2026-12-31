package com.ticketing.model;

import java.time.LocalDateTime;

public class Event {

    private Long id;
    private String name;
    private LocalDateTime dateTime;
    private double basePrice;
    private Venue venue;

    public Event(String name, LocalDateTime dateTime, double basePrice, Venue venue) {
        setName(name);
        setDateTime(dateTime);
        setBasePrice(basePrice);
        setVenue(venue);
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

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    // Past dates are allowed here: buying a ticket for a past event is what gets refused
    public void setDateTime(LocalDateTime dateTime) {
        if (dateTime == null) {
            throw new IllegalArgumentException("Date must not be null");
        }
        this.dateTime = dateTime;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice < 0) {
            throw new IllegalArgumentException("Price must not be below 0");
        }
        this.basePrice = basePrice;
    }

    public Venue getVenue() {
        return venue;
    }

    public void setVenue(Venue venue) {
        if (venue == null) {
            throw new IllegalArgumentException("Venue must not be null");
        }
        this.venue = venue;
    }
}
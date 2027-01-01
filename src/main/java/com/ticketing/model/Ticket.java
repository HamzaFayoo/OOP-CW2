package com.ticketing.model;

public abstract class Ticket {

    private Long id;
    private Event event;
    private Attendee attendee;
    private double pricePaid;

    protected Ticket(Event event, Attendee attendee) {
        setEvent(event);
        setAttendee(attendee);
    }

    public abstract double calculatePrice();

    public abstract String getType();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        if (event == null) {
            throw new IllegalArgumentException("Event must not be null");
        }
        this.event = event;
    }

    public Attendee getAttendee() {
        return attendee;
    }

    public void setAttendee(Attendee attendee) {
        if (attendee == null) {
            throw new IllegalArgumentException("Attendee must not be null");
        }
        this.attendee = attendee;
    }

    public double getPricePaid() {
        return pricePaid;
    }

    public void setPricePaid(double pricePaid) {
        if (pricePaid < 0) {
            throw new IllegalArgumentException("Price paid must not be below 0");
        }
        this.pricePaid = pricePaid;
    }
}
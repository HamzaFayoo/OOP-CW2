package com.ticketing.model;

public class ConcessionTicket extends Ticket {

    private final double discountPercent;

    public ConcessionTicket(Event event, Attendee attendee, double discountPercent) {
        super(event, attendee);
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculatePrice() {
        return getEvent().getBasePrice() * (1 - discountPercent / 100);
    }

    @Override
    public String getType() {
        return "CONCESSION";
    }
}

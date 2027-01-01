package com.ticketing.model;

public class StandardTicket extends Ticket {

    public StandardTicket(Event event, Attendee attendee) {
        super(event, attendee);
    }

    @Override
    public double calculatePrice() {
        return getEvent().getBasePrice();
    }

    @Override
    public String getType() {
        return "STANDARD";
    }
}
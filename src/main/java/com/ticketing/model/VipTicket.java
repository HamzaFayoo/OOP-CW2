package com.ticketing.model;

public class VipTicket extends Ticket {

    private final double surchargePercent;

    public VipTicket(Event event, Attendee attendee, double surchargePercent) {
        super(event, attendee);
        this.surchargePercent = surchargePercent;
    }

    @Override
    public double calculatePrice() {
        return getEvent().getBasePrice() * (1 + surchargePercent / 100);
    }

    @Override
    public String getType() {
        return "VIP";
    }
}
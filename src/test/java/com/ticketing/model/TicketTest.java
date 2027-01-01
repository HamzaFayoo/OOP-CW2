package com.ticketing.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TicketTest {

    private final Venue venue = new Venue("Town Hall", 200);
    private final Event event =
            new Event("Concert", LocalDateTime.of(2027, 6, 1, 19, 30), 50.0, venue);
    private final Attendee attendee = new Attendee("Sara", "sara@example.com");

    @Test
    void standardTicketCostsBasePrice() {
        Ticket ticket = new StandardTicket(event, attendee);
        assertEquals(50.0, ticket.calculatePrice(), 0.001);
    }

    @Test
    void vipTicketAddsSurcharge() {
        Ticket ticket = new VipTicket(event, attendee, 50);
        assertEquals(75.0, ticket.calculatePrice(), 0.001);
    }

    @Test
    void concessionTicketTakesOffDiscount() {
        Ticket ticket = new ConcessionTicket(event, attendee, 20);
        assertEquals(40.0, ticket.calculatePrice(), 0.001);
    }
}
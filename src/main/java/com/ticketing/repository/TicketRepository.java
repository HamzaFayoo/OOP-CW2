package com.ticketing.repository;

import com.ticketing.model.Ticket;

import java.util.List;

public interface TicketRepository extends CrudStore<Ticket, Long> {
    List<Ticket> findByEventId(Long eventId);
    List<Ticket> findByAttendeeId(Long attendeeId);
}

package com.ticketing.repository;

import com.ticketing.model.Ticket;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryTicketRepository implements TicketRepository {

    private final Map<Long, Ticket> tickets = new LinkedHashMap<>();
    private long nextId = 1;

    @Override
    public Ticket save(Ticket ticket) {
        if (ticket.getId() == null) {
            ticket.setId(nextId++);
        }
        tickets.put(ticket.getId(), ticket);
        return ticket;
    }

    @Override
    public Optional<Ticket> findById(Long id) {
        return Optional.ofNullable(tickets.get(id));
    }

    @Override
    public List<Ticket> findAll() {
        return new ArrayList<>(tickets.values());
    }

    @Override
    public void deleteById(Long id) {
        tickets.remove(id);
    }

    @Override
    public List<Ticket> findByEventId(Long eventId) {
        List<Ticket> matches = new ArrayList<>();
        for (Ticket ticket : tickets.values()) {
            if (ticket.getEvent().getId().equals(eventId)) {
                matches.add(ticket);
            }
        }
        return matches;
    }

    @Override
    public List<Ticket> findByAttendeeId(Long attendeeId) {
        List<Ticket> matches = new ArrayList<>();
        for (Ticket ticket : tickets.values()) {
            if (ticket.getAttendee().getId().equals(attendeeId)) {
                matches.add(ticket);
            }
        }
        return matches;
    }
}
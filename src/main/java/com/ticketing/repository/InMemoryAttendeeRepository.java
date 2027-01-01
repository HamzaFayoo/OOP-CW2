package com.ticketing.repository;

import com.ticketing.model.Attendee;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryAttendeeRepository implements AttendeeRepository {

    private final Map<Long, Attendee> attendees = new LinkedHashMap<>();
    private long nextId = 1;

    @Override
    public Attendee save(Attendee attendee) {
        if (attendee.getId() == null) {
            attendee.setId(nextId++);
        }
        attendees.put(attendee.getId(), attendee);
        return attendee;
    }

    @Override
    public Optional<Attendee> findById(Long id) {
        return Optional.ofNullable(attendees.get(id));
    }

    @Override
    public List<Attendee> findAll() {
        return new ArrayList<>(attendees.values());
    }

    @Override
    public void deleteById(Long id) {
        attendees.remove(id);
    }
}

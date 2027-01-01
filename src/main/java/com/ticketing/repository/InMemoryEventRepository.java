package com.ticketing.repository;

import com.ticketing.model.Event;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryEventRepository implements EventRepository {

    private final Map<Long, Event> events = new LinkedHashMap<>();
    private long nextId = 1;

    @Override
    public Event save(Event event) {
        if (event.getId() == null) {
            event.setId(nextId++);
        }
        events.put(event.getId(), event);
        return event;
    }

    @Override
    public Optional<Event> findById(Long id) {
        return Optional.ofNullable(events.get(id));
    }

    @Override
    public List<Event> findAll() {
        return new ArrayList<>(events.values());
    }

    @Override
    public void deleteById(Long id) {
        events.remove(id);
    }
}

package com.ticketing.repository;

import com.ticketing.model.Venue;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryVenueRepository implements VenueRepository {

    private final Map<Long, Venue> venues = new LinkedHashMap<>();
    private long nextId = 1;

    @Override
    public Venue save(Venue venue) {
        if (venue.getId() == null) {
            venue.setId(nextId++);
        }
        venues.put(venue.getId(), venue);
        return venue;
    }

    @Override
    public Optional<Venue> findById(Long id) {
        return Optional.ofNullable(venues.get(id));
    }

    @Override
    public List<Venue> findAll() {
        return new ArrayList<>(venues.values());
    }

    @Override
    public void deleteById(Long id) {
        venues.remove(id);
    }
}

package com.ticketing.config;

import com.ticketing.model.Attendee;
import com.ticketing.model.Event;
import com.ticketing.model.Venue;
import com.ticketing.repository.AttendeeRepository;
import com.ticketing.repository.EventRepository;
import com.ticketing.repository.VenueRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {

    private final VenueRepository venues;
    private final EventRepository events;
    private final AttendeeRepository attendees;

    public DataLoader(VenueRepository venues, EventRepository events, AttendeeRepository attendees) {
        this.venues = venues;
        this.events = events;
        this.attendees = attendees;
    }

    @Override
    public void run(String... args) {
        // Venues are saved first because each event needs one
        Venue hall = venues.save(new Venue("Town Hall", 200));
        Venue studio = venues.save(new Venue("Small Studio", 3)); // tiny, to show an event selling out
        Venue arena = venues.save(new Venue("City Arena", 5000));
        Venue theatre = venues.save(new Venue("Grand Theatre", 800));
        Venue stadium = venues.save(new Venue("Riverside Stadium", 20000));

        events.save(new Event("Jazz Night", LocalDateTime.of(2027, 3, 12, 19, 30), 50.0, hall));
        events.save(new Event("Acoustic Session", LocalDateTime.of(2027, 4, 9, 20, 0), 50.0, studio));
        events.save(new Event("Summer Concert", LocalDateTime.of(2026, 6, 20, 18, 0), 50.0, arena)); // past, to show a refused purchase
        events.save(new Event("Comedy Gala", LocalDateTime.of(2027, 5, 21, 19, 0), 30.0, theatre));
        events.save(new Event("Football Final", LocalDateTime.of(2027, 5, 29, 15, 0), 80.0, stadium));

        attendees.save(new Attendee("Sara Khan", "sara@example.com"));
        attendees.save(new Attendee("James Lee", "james@example.com"));
        attendees.save(new Attendee("Amira Patel", "amira@example.com"));
        attendees.save(new Attendee("Tom Evans", "tom@example.com"));
        attendees.save(new Attendee("Chloe Martin", "chloe@example.com"));

        System.out.println("Loaded " + venues.findAll().size() + " venues, "
                + events.findAll().size() + " events, "
                + attendees.findAll().size() + " attendees");
    }
}

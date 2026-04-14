package com.example.ticket_booking.service;

import com.example.ticket_booking.entity.Event;
import com.example.ticket_booking.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// @Service tells Spring: "This class contains business logic"
@Service
public class EventService {

    private final EventRepository eventRepository; //permanent refernce

    // Constructor Injection - Spring automatically passes the repository here
    // You don't create it yourself, Spring "injects" it for you
    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;//assigned once, locked forever
    }

    // Get ALL events
    public List<Event> getAllEvents() {
        return eventRepository.findAll();//uses repository to talk to db
    }

    // Get ONE event by its ID
    public Optional<Event> getEventById(Long id) {
        // Optional means: "this might be empty if the ID doesn't exist"
        return eventRepository.findById(id);
    }

    // Create a NEW event
    public Event createEvent(Event event) {
        // When we create an event, available seats = total seats
        event.setAvailableSeats(event.getTotalSeats());
        return eventRepository.save(event);
    }

    // Delete an event
    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }
}

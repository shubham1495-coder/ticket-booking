package com.example.ticket_booking.controller;


import com.example.ticket_booking.entity.Event;
import com.example.ticket_booking.service.EventService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //handle http requests and return json
@RequestMapping("/api/events") //all urls here start with /api/events
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    // GET/api/events -> return all events
    @GetMapping
    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }

    // GET/api/events/5 -> return event with id 5
    @GetMapping("/{id}")
    public ResponseEntity<Event> getEventById(@PathVariable Long id) {
        return eventService.getEventById(id)
                .map(ResponseEntity::ok) //found -> 200
                .orElse(ResponseEntity.notFound().build()); // not found ->404
    }


    // POST /api/events ->create a new event
    @PostMapping
    public Event createEvent(@RequestBody Event event) {
        return eventService.createEvent(event);
    }


    // DELETE/api/events/5 ->delete event with id 5
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEventById(@PathVariable Long id) {
        eventService.deleteEvent(id);
        return ResponseEntity.ok().build(); //204 no content
    }

}

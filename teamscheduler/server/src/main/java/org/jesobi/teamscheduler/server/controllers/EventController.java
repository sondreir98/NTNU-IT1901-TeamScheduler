package org.jesobi.teamscheduler.server.controllers;

import org.jesobi.teamscheduler.domain.models.Event;
import org.jesobi.teamscheduler.server.services.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    @Autowired
    private EventService eventService;

    @GetMapping
    public List<Event> getAllEvents(
        @RequestParam(required = false) String location,
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) String sort) {
        List<Event> events = eventService.getAllEvents();
        System.out.println("EventService returned events: " + events); // Debugging line
        return events;
    }

    @GetMapping("/{id}")
    public Event getEventById(@PathVariable int id) {
        return eventService.getEventById(id);
    }

    @PostMapping
    public Event addEvent(@RequestBody Event event) {
        return eventService.addEvent(event);
    }

    @DeleteMapping("/{id}")
    public void removeEvent(@PathVariable String id) {
        System.out.println("Backend received DELETE request for ID: " + id);
        eventService.removeEventById(id);
    }

    // Clear all events
    @DeleteMapping
    public void clearEvents() {
        eventService.clearEvents();
    }

    // Save events to file
    @PostMapping("/save")
    public void saveEvents() throws IOException {
        eventService.saveEvents();
    }

    // Load events from file
    @PostMapping("/load")
    public void loadEvents() {
        eventService.loadEvents();
    }

    @PutMapping("/{id}")
    public Event updateEvent(@PathVariable String id, @RequestBody Event updatedEvent) {
        System.out.println("Received update request for ID: " + id + " with body: " + updatedEvent);
        return eventService.updateEvent(id, updatedEvent);
    }
}

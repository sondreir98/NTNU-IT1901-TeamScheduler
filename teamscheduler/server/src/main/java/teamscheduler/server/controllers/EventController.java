package teamscheduler.server.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import teamscheduler.domain.models.Event;
import teamscheduler.server.services.EventService;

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


    // Retrieve an event by ID
    @GetMapping("/{id}")
    public Event getEventById(@PathVariable int id) {
        return eventService.getEventById(id);
    }

    // Add a new event
    @PostMapping
    public Event addEvent(@RequestBody Event event) {
        return eventService.addEvent(event);
    }

    // Remove an event by ID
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

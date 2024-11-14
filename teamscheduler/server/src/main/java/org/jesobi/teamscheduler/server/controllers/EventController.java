package org.jesobi.teamscheduler.server.controllers;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import org.jesobi.teamscheduler.domain.models.Event;
import org.jesobi.teamscheduler.server.services.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for handling CRUD operations on events.
 * Provides endpoints to retrieve, add, delete, update, save, and load events.
 */
@RestController
@RequestMapping("/api/events")
public class EventController {

    @Autowired
    EventService eventService;

    /**
     * Retrieves all events, optionally filtered by location, start date, or sorted by specified criteria.
     *
     * @param location optional location filter
     * @param startDate optional start date filter
     * @param sort optional sorting parameter
     * @return a list of events matching the provided filters
     */
    @GetMapping
    public List<Event> getAllEvents(
        @RequestParam(required = false) String location,
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) String sort) {
        List<Event> events = eventService.getAllEvents();
        System.out.println("EventService returned events: " + events); // Debugging line
        return events;
    }

    /**
     * Retrieves an event by its ID.
     *
     * @param id the ID of the event to retrieve
     * @return the event with the specified ID
     */
    @GetMapping("/{id}")
    public Event getEventById(@PathVariable int id) {
        return eventService.getEventById(id);
    }

    /**
     * Adds a new event.
     *
     * @param event the event to add
     * @return the added event
     */
    @PostMapping
    public Event addEvent(@RequestBody Event event) {
        return eventService.addEvent(event);
    }

    /**
     * Removes an event by its ID.
     *
     * @param id the ID of the event to remove
     */
    @DeleteMapping("/{id}")
    public void removeEvent(@PathVariable String id) {
        System.out.println("Backend received DELETE request for ID: " + id);
        eventService.removeEventById(id);
    }

    /**
     * Clears all events.
     */
    @DeleteMapping
    public void clearEvents() {
        eventService.clearEvents();
    }

    /**
     * Saves all events to a file.
     *
     * @throws IOException if an error occurs while saving events
     */
    @PostMapping("/save")
    public void saveEvents() throws IOException {
        eventService.saveEvents();
    }

    /**
     * Loads events from a file.
     */
    @PostMapping("/load")
    public void loadEvents() {
        eventService.loadEvents();
    }

    /**
     * Updates an existing event by its ID with new details.
     *
     * @param id the ID of the event to update
     * @param updatedEvent the updated event details
     * @return the updated event
     */
    @PutMapping("/{id}")
    public Event updateEvent(@PathVariable String id, @RequestBody Event updatedEvent) {
        System.out.println("Received update request for ID: " + id + " with body: " + updatedEvent);
        return eventService.updateEvent(id, updatedEvent);
    }
}

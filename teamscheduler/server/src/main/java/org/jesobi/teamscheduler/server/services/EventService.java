package org.jesobi.teamscheduler.server.services;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.jesobi.teamscheduler.domain.managers.SchedulerManager;
import org.jesobi.teamscheduler.domain.models.Event;
import org.jesobi.teamscheduler.domain.services.StorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Provides services to manage events, including adding, updating, deleting,
 * filtering, and saving/loading events. Uses {@link SchedulerManager} for event management.
 */
@Service
public class EventService {

    private final SchedulerManager schedulerManager;

    /**
     * Constructs an EventService with the specified storage service.
     *
     * @param storageService the storage service to be used by SchedulerManager
     */
    @Autowired
    public EventService(StorageService storageService) {
        this.schedulerManager = new SchedulerManager(storageService);
    }

     // Additional constructor for testing
     public EventService(SchedulerManager schedulerManager) {
        this.schedulerManager = schedulerManager;
    }

    /**
     * Retrieves all events.
     *
     * @return a list of all events
     */
    public List<Event> getAllEvents() {
        return schedulerManager.getEvents();
    }

    /**
     * Retrieves an event by its index-based ID.
     *
     * @param id the index-based ID of the event
     * @return the event at the specified index, or null if not found
     */
    public Event getEventById(int id) {
        List<Event> events = schedulerManager.getEvents();
        if (id >= 0 && id < events.size()) {
            return events.get(id);
        }
        return null;
    }

    /**
     * Adds a new event to the scheduler.
     *
     * @param event the event to be added
     * @return the added event
     */
    public Event addEvent(Event event) {
        System.out.println("EventService adding event: " + event);
        schedulerManager.addEvent(event);
        return event;
    }

    /**
     * Removes an event by its unique identifier.
     *
     * @param id the unique ID (UUID) of the event to be removed
     */
    public void removeEventById(String id) {
        List<Event> events = schedulerManager.getEvents();
        events.removeIf(event -> event.getId().equals(id));
    }

    /**
     * Clears all events from the scheduler.
     */
    public void clearEvents() {
        schedulerManager.clearEvents();
    }

    /**
     * Saves all events to persistent storage.
     *
     * @throws IOException if an I/O error occurs during saving
     */
    public void saveEvents() throws IOException {
        schedulerManager.saveEvents();
    }

    /**
     * Loads events from persistent storage.
     */
    public void loadEvents() {
        schedulerManager.loadEvents();
    }

    /**
     * Updates an existing event by its unique identifier.
     *
     * @param id the unique ID (UUID) of the event to be updated
     * @param updatedEvent the updated event details
     * @return the updated event
     * @throws IllegalArgumentException if no event with the specified ID is found
     */
    public Event updateEvent(String id, Event updatedEvent) {
        List<Event> events = schedulerManager.getEvents();
        for (Event existingEvent : events) {
            if (existingEvent.getId().equals(id)) {
                existingEvent.setEventName(updatedEvent.getEventName());
                existingEvent.setStartDateTime(updatedEvent.getStartDateTime());
                existingEvent.setEndDateTime(updatedEvent.getEndDateTime());
                existingEvent.setDescription(updatedEvent.getDescription());
                existingEvent.setLocation(updatedEvent.getLocation());
                return existingEvent;
            }
        }
        throw new IllegalArgumentException("Event with ID " + id + " not found");
    }

    /**
     * Filters events based on location, start date, and optional sorting by start date.
     *
     * @param location the location to filter by (case-insensitive), or null to ignore
     * @param startDate the start date to filter by, or null to ignore
     * @param sort optional sort parameter ("startDate" to sort by start date)
     * @return a list of events matching the specified filters
     */
    public List<Event> getEventsFiltered(String location, LocalDate startDate, String sort) {
        List<Event> events = schedulerManager.getEvents();

        if (location != null && !location.isEmpty()) {
            events = events.stream()
                .filter(event -> event.getLocation() != null && event.getLocation().equalsIgnoreCase(location))
                .collect(Collectors.toList());
        }

        if (startDate != null) {
            events = events.stream()
                .filter(event -> event.getStartDateTime().toLocalDate().equals(startDate))
                .collect(Collectors.toList());
        }

        if ("startDate".equalsIgnoreCase(sort)) {
            events = events.stream()
                .sorted(Comparator.comparing(Event::getStartDateTime))
                .collect(Collectors.toList());
        }

        return events;
    }
}

package teamscheduler.server.services;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import teamscheduler.domain.managers.SchedulerManager;
import teamscheduler.domain.models.Event;
import teamscheduler.domain.services.StorageService;


@Service
public class EventService {

    private final SchedulerManager schedulerManager;

    @Autowired
    public EventService(StorageService storageService) {
        this.schedulerManager = new SchedulerManager(storageService);
    }

    public List<Event> getAllEvents() {
        return schedulerManager.getEvents();
    }

    public Event getEventById(int id) {
        List<Event> events = schedulerManager.getEvents();
        if (id >= 0 && id < events.size()) {
            return events.get(id);
        }
        return null; // or throw an exception if preferred
    }

    public Event addEvent(Event event) {
        System.out.println("EventService adding event: " + event);
        schedulerManager.addEvent(event);
        return event;
    }

    // public void removeEventById(int id) {
    //     List<Event> events = schedulerManager.getEvents();
    //     if (id >= 0 && id < events.size()) {
    //         Event event = events.get(id);
    //         schedulerManager.removeEvent(event);
    //     }
    // }

    public void removeEventById(String id) {
        List<Event> events = schedulerManager.getEvents();
        events.removeIf(event -> event.getId().equals(id)); // Match by UUID and remove
    }
    


    public void clearEvents() {
        schedulerManager.clearEvents();
    }

    public void saveEvents() throws IOException {
        schedulerManager.saveEvents();
    }

    public void loadEvents() {
        schedulerManager.loadEvents();
    }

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
    

    public List<Event> getEventsFiltered(String location, LocalDate startDate, String sort) {
    List<Event> events = schedulerManager.getEvents();
    
    // Filter by location
    if (location != null && !location.isEmpty()) {
        events = events.stream()
            .filter(event -> event.getLocation() != null && event.getLocation().equalsIgnoreCase(location))
            .collect(Collectors.toList());
    }

    // Filter by start date
    if (startDate != null) {
        events = events.stream()
            .filter(event -> event.getStartDateTime().toLocalDate().equals(startDate))
            .collect(Collectors.toList());
    }

    // Sort by start date if requested
    if ("startDate".equalsIgnoreCase(sort)) {
        events = events.stream()
            .sorted(Comparator.comparing(Event::getStartDateTime))
            .collect(Collectors.toList());
    }

    return events;
}


    
}

package org.teamscheduler.core;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;



public class TeamScheduler implements SchedulerService {
    
      //lagre events
    private List<Event> events = new ArrayList<>();
    private StorageService storageService;


    public TeamScheduler() {
        this(true); 
    }

    public TeamScheduler(boolean loadFromFile) {
        events = new ArrayList<>();
        storageService = new StorageHandler();
        if (loadFromFile) {
            loadEvents();
        }
    }

    @Override
    public void addEvent(Event event) {
        events.add(event);
    }

    @Override
    public void removeEvent(Event event) {
        events.remove(event);
    }
    
    @Override
    public List<Event> getEvents() {
        return events;
    }

     // printe alle events (for testing)
    public void printEvents() {
        for (Event event : events) {
            System.out.println(event);
        }
    }
    
    @Override
    public void saveEvents() throws IOException {
        storageService.saveEvents(events);
    }

    @Override
    public void saveEvents(String filePath) throws IOException {
        storageService.saveEvents(events, filePath);
    }

    @Override
    public void clearEvents() {
        events.clear();
    }

    @Override
    public void loadEvents() {
        events = storageService.loadEvents();
    }

    @Override
    public void loadEvents(String filePath) throws IOException, ClassNotFoundException {
        events = storageService.loadEvents(filePath);
    }

    public static void main(String[] args) {
        System.out.println("Hello, Team Scheduler!");
    }
}

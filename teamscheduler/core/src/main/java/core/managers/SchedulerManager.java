package core.managers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import core.services.SchedulerService;
import core.services.StorageService;
import core.models.Event;

public class SchedulerManager implements SchedulerService {
    private List<Event> events;
    private StorageService storageService;

    public SchedulerManager(StorageService storageService) {
        this.events = new ArrayList<>();
        this.storageService = storageService;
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

    @Override
    public void clearEvents() {
        events.clear();
    }

    @Override
    public void syncWithStorage(boolean loadFromFile) {
        if (loadFromFile) {
            try {
                events = storageService.loadEvents();
            } catch (IOException e) {
                e.printStackTrace();
                events = new ArrayList<>();
            }
        } else {
            try {
                storageService.saveEvents(events);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}

package teamscheduler.domain.managers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import teamscheduler.domain.models.Event;
import teamscheduler.domain.services.SchedulerService;
import teamscheduler.domain.services.StorageService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class SchedulerManager implements SchedulerService {
    private List<Event> events;
    private final StorageService storageService;

    public SchedulerManager(StorageService storageService) {
        this(storageService, true);
    }

    @Autowired
    public SchedulerManager(StorageService storageService, boolean loadFromFile) {
        this.events = new ArrayList<>();
        this.storageService = storageService;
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
        try {
            events = storageService.loadEvents();
        } catch (IOException e) {
            e.printStackTrace();
            events = new ArrayList<>();
        }
    }

    @Override
    public void loadEvents(String filePath) throws IOException {
        events = storageService.loadEvents(filePath);
    }

    public static void main(String[] args) {
        System.out.println("Hello, Team Scheduler!");
    }
}

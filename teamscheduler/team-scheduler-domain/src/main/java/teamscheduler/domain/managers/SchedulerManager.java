package teamscheduler.domain.managers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import teamscheduler.domain.models.Event;
import teamscheduler.domain.services.SchedulerService;
import teamscheduler.domain.services.StorageService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * A service class that manages storage and the state of events in a session.
 * Implements a SchedulerService as an out-adapter.
 * @see StorageService
 */
@Service
public class SchedulerManager implements SchedulerService {
    private final List<Event> events;
    private final StorageService storageService;

    /**
     * Constructs an overloaded SchedulerManager that loads files from persistence by default.
     * @param storageService injects a StorageService for saving and loading from persistence.
     * @throws IllegalArgumentException if storageService is null.
     */
    @Autowired
    public SchedulerManager(StorageService storageService) {
        this(storageService, true);
    }

    /**
     * Constructs a new SchedulerManager to store events loading and saving event-files to persistence
     * @param storageService injects a StorageService for saving and loading from persistence.
     * @param loadFromFile will immediately load from file if true.
     * @throws IllegalArgumentException if storageService is null.
     */
    public SchedulerManager(StorageService storageService, @Value("${scheduler.loadFromFile:false}") boolean loadFromFile) {
        if (storageService == null) {
            throw new IllegalArgumentException("storageService cannot be null");
        }
        this.storageService = storageService;
        this.events = new ArrayList<>();

        if (loadFromFile) {
            try {
                loadEvents();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Adds events locally to the current state of the SchedulerManager
     * @param event : the new event to be added, requires NonNull
     */
    @NonNull
    @Override
    public void addEvent(Event event) {
        this.events.add(event);
    }

    /**
     * Removes an event from the SchedulerMangers list of events
     * @param event : the event to be removed, requires NonNull
     */
    @NonNull
    @Override
    public void removeEvent(Event event) {
        if (!this.events.contains(event)) {
            throw new IllegalArgumentException("Event does not exist");
        }
        this.events.remove(event);
    }

    /**
     * Returns the events in the current session.
     * @return List<Event> of the events for this session.
     */
    @Override
    public List<Event> getEvents() {
        return this.events;
    }

    /**
     * Saves the events of the session to file at DEFAULT_FILE_PATH.
     * @throws IOException if an error occurs when attempting to save the file.
    */
     @Override
    public void saveEvents() throws IOException {
        storageService.saveEvents(events);
    }

    /**
     * Saves the events of the session.
     * @param filePath : the path to where the file should be saved.
     * @throws IOException if an error occurs when attempting to save the file.
     */
    @Override
    public void saveEvents(String filePath) throws IOException {
        storageService.saveEvents(events, filePath);
    }

    /**
     * clears this SchedulerManagers list of events
     */
    @Override
    public void clearEvents() {
        events.clear();
    }

    /**
     * Loads events from the users storage into this SchedulerMangers list of events.
     * Loads the events from default file path
     * @throws IOException if an error occurs when loading events from file.
     */
    @Override
    public void loadEvents() throws IOException {
        storageService.loadEvents()
            .stream()
            .filter(e -> !this.events.contains(e))
            .forEach(e -> this.events.add(e));
    }

    /**
     * Loads events from the users storage into this SchedulerMangers list of events.
     * @param filePath the filepath of the file that is loaded.
     * @throws IOException if an error occurs when loading events from file.
     */
    @Override
    public void loadEvents(String filePath) throws IOException {
        List<Event> newEvents = storageService.loadEvents(filePath);
        newEvents.stream()
            .filter(e -> !this.events.contains(e))
            .forEach(e -> this.events.add(e));
    }


    public static void main(String[] args) {
        System.out.println("Hello, Team Scheduler!");
    }
}

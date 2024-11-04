package teamscheduler.persistence.implementations;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import teamscheduler.domain.models.Event;
import teamscheduler.domain.services.StorageService;
import teamscheduler.persistence.mappers.EventMapper;

public class StorageHandler implements StorageService {

    private static final String DEFAULT_FILE_PATH = "events.json";
    private final EventMapper eventMapper; // Add EventMapper instance

    public StorageHandler() {
        this.eventMapper = new EventMapper(); // Initialize EventMapper
    }

    @Override
    public void saveEvents(List<Event> events, String filePath) throws IOException {
        String json = eventMapper.toJson(events); // Use EventMapper to convert events to JSON
        File file = new File(filePath);
        // Write JSON to file
        java.nio.file.Files.writeString(file.toPath(), json);
    }

    @Override
    public void saveEvents(List<Event> events) throws IOException {
        saveEvents(events, DEFAULT_FILE_PATH);
    }

    @Override
    public List<Event> loadEvents(String filePath) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        String json = java.nio.file.Files.readString(file.toPath()); // Read JSON from file
        return eventMapper.fromJson(json); // Use EventMapper to convert JSON to events
    }

    @Override
    public List<Event> loadEvents() throws IOException {
        return loadEvents(DEFAULT_FILE_PATH);
    }
}

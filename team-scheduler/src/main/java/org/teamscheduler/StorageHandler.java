package org.teamscheduler;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class StorageHandler {
    private ObjectMapper objectMapper = new ObjectMapper();

    public StorageHandler() {
        // Register the JavaTimeModule to handle Java 8 date/time types
        objectMapper.registerModule(new JavaTimeModule());
    }

    public void saveEvents(List<Event> events, String filePath) throws IOException {
        objectMapper.writeValue(new File(filePath), events);
    }

    public List<Event> loadEvents(String filePath) throws IOException {
        return objectMapper.readValue(new File(filePath), new TypeReference<List<Event>>() {
        });
    }

    // Optional default file (if no specific file is provided)
    public void saveEvents(List<Event> events) throws IOException {
        saveEvents(events, "events.json");
    }

    public List<Event> loadEvents() {
        try {
            return loadEvents("events.json");
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}

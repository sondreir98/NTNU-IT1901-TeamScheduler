package org.jesobi.teamscheduler.persistence.implementations;

import org.jesobi.teamscheduler.domain.mappers.EventMapper;
import org.jesobi.teamscheduler.domain.models.Event;
import org.jesobi.teamscheduler.domain.services.StorageService;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of the {@link StorageService} interface for handling storage and retrieval of events.
 * This class provides methods to save and load events to and from JSON files using an {@link EventMapper}.
 */
public class StorageHandler implements StorageService {

    private static final String DEFAULT_FILE_PATH = "events.json";
    private final EventMapper eventMapper;

    /**
     * Constructs a new StorageHandler with a default EventMapper instance.
     */
    public StorageHandler() {
        this.eventMapper = new EventMapper();
    }

    /**
     * Saves a list of events to the specified file path as a JSON string.
     *
     * @param events   the list of events to save
     * @param filePath the file path to save the events to
     * @throws IOException if an error occurs while writing to the file
     */
    @Override
    public void saveEvents(List<Event> events, String filePath) throws IOException {
        String json = eventMapper.toJson(events);
        File file = new File(filePath);
        java.nio.file.Files.writeString(file.toPath(), json);
    }

    /**
     * Saves a list of events to the default file path as a JSON string.
     *
     * @param events the list of events to save
     * @throws IOException if an error occurs while writing to the file
     */
    @Override
    public void saveEvents(List<Event> events) throws IOException {
        saveEvents(events, DEFAULT_FILE_PATH);
    }

    /**
     * Loads a list of events from the specified file path.
     * If the file does not exist, an empty list is returned.
     *
     * @param filePath the file path to load events from
     * @return a list of events loaded from the file, or an empty list if the file does not exist
     * @throws IOException if an error occurs while reading the file
     */
    @Override
    public List<Event> loadEvents(String filePath) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        String json = java.nio.file.Files.readString(file.toPath());
        return eventMapper.fromJson(json);
    }

    /**
     * Loads a list of events from the default file path.
     * If the file does not exist, an empty list is returned.
     *
     * @return a list of events loaded from the file, or an empty list if the file does not exist
     * @throws IOException if an error occurs while reading the file
     */
    @Override
    public List<Event> loadEvents() throws IOException {
        return loadEvents(DEFAULT_FILE_PATH);
    }
}

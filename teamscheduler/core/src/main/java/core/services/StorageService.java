package core.services;

import java.io.IOException;
import java.util.List;

import core.models.Event;

public interface StorageService {
    void saveEvents(List<Event> events) throws IOException;
    void saveEvents(List<Event> events, String filePath) throws IOException;
    List<Event> loadEvents() throws IOException;
    List<Event> loadEvents(String filePath) throws IOException;
}
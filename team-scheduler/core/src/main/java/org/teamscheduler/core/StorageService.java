package org.teamscheduler.core;

import java.io.IOException;
import java.util.List;
public interface StorageService {
    void saveEvents(List<Event> events) throws IOException;
    void saveEvents(List<Event> events, String filePath) throws IOException;
    List<Event> loadEvents();
    List<Event> loadEvents(String filePath) throws IOException, ClassNotFoundException;
}

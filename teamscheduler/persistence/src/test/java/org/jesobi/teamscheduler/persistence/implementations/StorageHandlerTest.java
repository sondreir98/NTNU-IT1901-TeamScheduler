package org.jesobi.teamscheduler.persistence.implementations;


import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.jesobi.teamscheduler.domain.models.Event;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class StorageHandlerTest {
    private StorageHandler storageHandler;

    @BeforeEach
    void setUp() {
        storageHandler = new StorageHandler();
    }

    @Test
    void testSaveAndLoadEvents(@TempDir Path tempDir) throws IOException {
        // Arrange
        List<Event> events = List.of(
            new Event("Meeting", LocalDateTime.of(2024, 10, 20, 10, 0), LocalDateTime.of(2024, 10, 20, 12, 0))
        );
        File tempFile = tempDir.resolve("test_events.json").toFile();

        // Act
        storageHandler.saveEvents(events, tempFile.getPath());
        List<Event> loadedEvents = storageHandler.loadEvents(tempFile.getPath());

        // Assert
        assertEquals(events.size(), loadedEvents.size(), "Event count mismatch after loading");
        assertEquals(events.get(0).getEventName(), loadedEvents.get(0).getEventName(), "Event name mismatch");
        assertEquals(events.get(0).getStartDateTime(), loadedEvents.get(0).getStartDateTime(), "Start time mismatch");
        assertEquals(events.get(0).getEndDateTime(), loadedEvents.get(0).getEndDateTime(), "End time mismatch");
    }

    @Test
    void testLoadNonExistentFile(@TempDir Path tempDir) throws IOException {
        // Arrange
        File nonExistentFile = tempDir.resolve("nonexistent.json").toFile();

        // Act
        List<Event> loadedEvents = storageHandler.loadEvents(nonExistentFile.getPath());

        // Assert
        assertTrue(loadedEvents.isEmpty(), "Loading a non-existent file should return an empty list");
    }

    @Test
    void testDefaultFileSaveAndLoad(@TempDir Path tempDir) throws IOException {
        // Arrange
        List<Event> events = new ArrayList<>();
        events.add(new Event("Meeting", LocalDateTime.now(), LocalDateTime.now().plusHours(1)));
        storageHandler.saveEvents(events);

        // Act
        List<Event> loadedEvents = storageHandler.loadEvents();

        // Assert
        assertEquals(events.size(), loadedEvents.size(), "Event count mismatch");
        assertEquals(events.get(0).getEventName(), loadedEvents.get(0).getEventName(), "Event name mismatch");
    }
}

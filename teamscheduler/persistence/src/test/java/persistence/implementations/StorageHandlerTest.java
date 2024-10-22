/* (C)2024 */
package persistence.implementations;

import static org.junit.jupiter.api.Assertions.assertEquals;

import core.models.Event;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class StorageHandlerTest {

    private StorageHandler storageHandler;

    @BeforeEach
    public void setUp() {
        storageHandler = new StorageHandler();
    }

    @Test
    public void testSaveAndLoadEvents(@TempDir Path tempDir) throws IOException {
        List<Event> events =
                List.of(
                        new Event(
                                "Meeting",
                                LocalDateTime.of(2024, 10, 20, 10, 0),
                                LocalDateTime.of(2024, 10, 20, 12, 0)));

        File tempFile = tempDir.resolve("test_events.json").toFile();
        storageHandler.saveEvents(events, tempFile.getPath());

        List<Event> loadedEvents = storageHandler.loadEvents(tempFile.getPath());
        assertEquals(events.size(), loadedEvents.size());
        assertEquals(events.get(0).getEventName(), loadedEvents.get(0).getEventName());
    }
}

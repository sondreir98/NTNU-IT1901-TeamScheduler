package org.jesobi.teamscheduler.restapi.client;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;

import org.jesobi.teamscheduler.domain.models.Event;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test; // Import this for working with files
import org.junit.jupiter.api.io.TempDir;  // Import this for the @TempDir Path


class EventAPIClientTest {

    private EventAPIClient client;

    @BeforeEach
    void setUp() {
        client = new EventAPIClient(); // Use the no-argument constructor
    }

    @Test
    void testGetAllEvents() throws Exception {
        // Act
        List<Event> events = client.getAllEvents();

        // Assert
        assertNotNull(events, "Events list should not be null");
        assertTrue(events.size() >= 0, "Events list size should be zero or more");
    }

    @Test
    void testAddEvent() throws Exception {
        // Arrange
        Event event = new Event("Meeting", LocalDateTime.of(2024, 10, 20, 10, 0), LocalDateTime.of(2024, 10, 20, 12, 0));

        // Act
        Event addedEvent = client.addEvent(event);

        // Assert
        assertNotNull(addedEvent.getId(), "Added event should have an ID");
        assertEquals("Meeting", addedEvent.getEventName(), "Event name should match");
    }

    @Test
    void testDeleteEvent() throws Exception {
        // Arrange
        Event event = new Event("Temp Event", LocalDateTime.of(2024, 10, 20, 10, 0), LocalDateTime.of(2024, 10, 20, 12, 0));
        Event addedEvent = client.addEvent(event);

        // Act
        client.deleteEvent(addedEvent.getId());

        // Assert
        assertTrue(true, "No exception means delete was successful");
    }

    @Test
    void testUpdateEvent() throws Exception {
        // Arrange
        Event event = new Event("Old Meeting", LocalDateTime.of(2024, 10, 20, 10, 0), LocalDateTime.of(2024, 10, 20, 12, 0));
        Event addedEvent = client.addEvent(event);
        addedEvent.setEventName("Updated Meeting");

        // Act
        Event updatedEvent = client.updateEvent(addedEvent.getId(), addedEvent);

        // Assert
        assertEquals("Updated Meeting", updatedEvent.getEventName(), "Event name should be updated");
    }

    @Test
void testLoadEventsFromFile(@TempDir Path tempDir) throws Exception {
    // Arrange: Create a temporary JSON file with mock event data
    File tempFile = tempDir.resolve("test_events.json").toFile();
    String jsonContent = """
        [
            {
                "id": "12345",
                "eventName": "Meeting",
                "startDateTime": "2024-10-20T10:00:00",
                "endDateTime": "2024-10-20T12:00:00",
                "description": "Project discussion",
                "location": "Room 101"
            }
        ]
        """;
    Files.writeString(tempFile.toPath(), jsonContent);

    // Act: Call the method to load events from the file
    List<Event> events = client.loadEventsFromFile(tempFile);

    // Assert: Verify that the events were loaded correctly
    assertNotNull(events, "Loaded events list should not be null");
    assertEquals(1, events.size(), "The file should contain exactly one event");
    assertEquals("Meeting", events.get(0).getEventName(), "The event name should match the mock data");
    assertEquals("12345", events.get(0).getId(), "The event ID should match the mock data");
    assertEquals("Project discussion", events.get(0).getDescription(), "The event description should match the mock data");
    assertEquals("Room 101", events.get(0).getLocation(), "The event location should match the mock data");
}


    @Test
    void testClearEvents() throws Exception {
        // Act
        client.clearEvents();

        // Assert
        assertTrue(true, "No exception means clear was successful");
    }
}

package teamscheduler.domain.models;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

class EventTest {

    private Event event;
    private String eventName;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;
    private String description;
    private String location;

    @BeforeEach
    void setUp() {
        eventName = "IP1 Meeting";
        startDateTime = LocalDateTime.of(2024, 5, 20, 10, 0);
        endDateTime = LocalDateTime.of(2024, 5, 20, 12, 0);
        event = new Event(eventName, startDateTime, endDateTime);
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals(eventName, event.getEventName(), "Event name should match the constructor parameter.");
        assertEquals(startDateTime, event.getStartDateTime(),
                "Start date/time should match the constructor parameter.");
        assertEquals(endDateTime, event.getEndDateTime(), "End date/time should match the constructor parameter.");

        assertNull(event.getDescription(), "Description should be null initially.");
        assertNull(event.getLocation(), "Location should be null initially.");
    }

    @Test
    void testIdGeneration() {
        assertNotNull(event.getId(), "Event ID should be generated and not null.");
        // Create another event and ensure it has a different ID
        Event anotherEvent = new Event("New Meeting", LocalDateTime.now(), LocalDateTime.now().plusHours(1));
        assertNotEquals(event.getId(), anotherEvent.getId(), "Each Event ID should be unique.");
    }

    @Test
    void testSetters() {
        description = "Discuss project milestones.";
        location = "Realfagsbygget";

        event.setDescription(description);
        event.setLocation(location);
        event.setEventName("Updated IP1 Meeting");
        LocalDateTime newStartDateTime = LocalDateTime.of(2024, 5, 21, 11, 0);
        LocalDateTime newEndDateTime = LocalDateTime.of(2024, 5, 21, 13, 0);
        event.setStartDateTime(newStartDateTime);
        event.setEndDateTime(newEndDateTime);

        assertEquals("Updated IP1 Meeting", event.getEventName(), "Event name should be updated.");
        assertEquals(newStartDateTime, event.getStartDateTime(), "Start date/time should be updated.");
        assertEquals(newEndDateTime, event.getEndDateTime(), "End date/time should be updated.");
        assertEquals(description, event.getDescription(), "Description should be updated.");
        assertEquals(location, event.getLocation(), "Location should be updated.");
    }

    @Test
    void testToString() {
        String updatedDescription = "Initial meeting to set project goals.";
        String updatedLocation = "Realfagsbygget";
        event.setDescription(updatedDescription);
        event.setLocation(updatedLocation);

        String expectedString = "Event{id='" + event.getId() + '\'' +
                ", eventName='" + event.getEventName() + '\'' +
                ", startDateTime=" + event.getStartDateTime() +
                ", endDateTime=" + event.getEndDateTime() +
                ", description='" + updatedDescription + '\'' +
                ", location='" + updatedLocation + '\'' +
                '}';

        assertEquals(expectedString, event.toString(),
                "toString method should return the correct string representation.");
    }


    @Test
    void testSetEventNameNull() {
        event.setEventName(null);
        assertNull(event.getEventName(), "Event name should be null after setting it to null.");
    }

    @Test
    void testSetStartDateTimeNull() {
        event.setStartDateTime(null);
        assertNull(event.getStartDateTime(), "Start date/time should be null after setting it to null.");
    }

    @Test
    void testSetEndDateTimeNull() {
        event.setEndDateTime(null);
        assertNull(event.getEndDateTime(), "End date/time should be null after setting it to null.");
    }

    @Test
    void testSetDescriptionNull() {
        event.setDescription(null);
        assertNull(event.getDescription(), "Description should be null after setting it to null.");
    }

    @Test
    void testSetLocationNull() {
        event.setLocation(null);
        assertNull(event.getLocation(), "Location should be null after setting it to null.");
    }

    @Test
    public void testEventSerializationIncludesId() throws Exception {
        Event event = new Event("Meeting", LocalDateTime.now(), LocalDateTime.now().plusHours(1));
        event.setId("test-id");

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule()); // Register module for Java 8 date/time support
        
        String json = mapper.writeValueAsString(event);

        System.out.println("Serialized Event JSON: " + json);
        assertTrue(json.contains("\"id\":\"test-id\""));
    }
}

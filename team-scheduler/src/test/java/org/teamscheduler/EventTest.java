package org.teamscheduler;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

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
        assertEquals(startDateTime, event.getStartDateTime(), "Start date/time should match the constructor parameter.");
        assertEquals(endDateTime, event.getEndDateTime(), "End date/time should match the constructor parameter.");

        assertNull(event.getDescription(), "Description should be null initially.");
        assertNull(event.getLocation(), "Location should be null initially.");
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

        assertEquals("Updated Team Meeting", event.getEventName(), "Event name should be updated.");
        assertEquals(newStartDateTime, event.getStartDateTime(), "Start date/time should be updated.");
        assertEquals(newEndDateTime, event.getEndDateTime(), "End date/time should be updated.");
        assertEquals(description, event.getDescription(), "Description should be updated.");
        assertEquals(location, event.getLocation(), "Location should be updated.");
    }

    @Test
    void testToString() {
        event.setDescription("Initial meeting to set project goals.");
        event.setLocation("Realfagsbygget");

        String expectedString = "Event{" +
                "eventName='" + eventName + '\'' +
                ", startDateTime=" + startDateTime +
                ", endDateTime=" + endDateTime +
                ", description='" + description + '\'' +
                ", location='" + location + '\'' +
                '}';

        assertEquals(expectedString, event.toString(), "toString method should return the correct string representation.");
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
}
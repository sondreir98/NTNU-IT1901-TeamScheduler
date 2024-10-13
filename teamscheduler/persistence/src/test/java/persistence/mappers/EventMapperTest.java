package persistence.mappers;

import core.models.Event;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class EventMapperTest {

    @Test
    public void testToJsonSingleEvent() throws IOException {
        // Arrange
        Event event = new Event("Meeting", LocalDateTime.of(2024, 10, 13, 14, 0),
                LocalDateTime.of(2024, 10, 13, 15, 0));
        event.setDescription("Team Meeting");
        event.setLocation("Office");

        // Act
        String json = EventMapper.toJson(event);

        // Assert
        assertTrue(json.contains("Meeting"));
        assertTrue(json.contains("2024-10-13T14:00"));
        assertTrue(json.contains("2024-10-13T15:00"));
        assertTrue(json.contains("Team Meeting"));
        assertTrue(json.contains("Office"));
    }

    @Test
    public void testFromJsonSingleEvent() throws IOException {
        // Arrange
        String json = """
        {
          "eventName": "Meeting",
          "startDateTime": "2024-10-13T14:00",
          "endDateTime": "2024-10-13T15:00",
          "description": "Team Meeting",
          "location": "Office"
        }
        """;

        // Act
        Event event = EventMapper.fromJsonSingle(json);

        // Assert
        assertEquals("Meeting", event.getEventName());
        assertEquals(LocalDateTime.of(2024, 10, 13, 14, 0), event.getStartDateTime());
        assertEquals(LocalDateTime.of(2024, 10, 13, 15, 0), event.getEndDateTime());
        assertEquals("Team Meeting", event.getDescription());
        assertEquals("Office", event.getLocation());
    }

    @Test
    public void testToJsonListOfEvents() throws IOException {
        // Arrange
        List<Event> events = Arrays.asList(
                new Event("Meeting", LocalDateTime.of(2024, 10, 13, 14, 0),
                        LocalDateTime.of(2024, 10, 13, 15, 0)),
                new Event("Workshop", LocalDateTime.of(2024, 10, 14, 10, 0),
                        LocalDateTime.of(2024, 10, 14, 12, 0))
        );

        events.get(0).setDescription("Team Meeting");
        events.get(0).setLocation("Office");
        events.get(1).setDescription("Skill Workshop");
        events.get(1).setLocation("Conference Room");

        // Act
        String json = EventMapper.toJson(events);

        // Assert
        assertTrue(json.contains("Meeting"));
        assertTrue(json.contains("Workshop"));
        assertTrue(json.contains("Office"));
        assertTrue(json.contains("Conference Room"));
    }

    @Test
    public void testFromJsonListOfEvents() throws IOException {
        // Arrange
        String json = """
        [
          {
            "eventName": "Meeting",
            "startDateTime": "2024-10-13T14:00:00",
            "endDateTime": "2024-10-13T15:00:00",
            "description": "Team Meeting",
            "location": "Office"
          },
          {
            "eventName": "Workshop",
            "startDateTime": "2024-10-14T10:00:00",
            "endDateTime": "2024-10-14T12:00:00",
            "description": "Skill Workshop",
            "location": "Conference Room"
          }
        ]
        """;

        // Act
        List<Event> events = EventMapper.fromJson(json);

        // Assert
        assertEquals(2, events.size());

        Event event1 = events.get(0);
        assertEquals("Meeting", event1.getEventName());
        assertEquals(LocalDateTime.of(2024, 10, 13, 14, 0), event1.getStartDateTime());
        assertEquals(LocalDateTime.of(2024, 10, 13, 15, 0), event1.getEndDateTime());
        assertEquals("Team Meeting", event1.getDescription());
        assertEquals("Office", event1.getLocation());

        Event event2 = events.get(1);
        assertEquals("Workshop", event2.getEventName());
        assertEquals(LocalDateTime.of(2024, 10, 14, 10, 0), event2.getStartDateTime());
        assertEquals(LocalDateTime.of(2024, 10, 14, 12, 0), event2.getEndDateTime());
        assertEquals("Skill Workshop", event2.getDescription());
        assertEquals("Conference Room", event2.getLocation());
    }

    
}

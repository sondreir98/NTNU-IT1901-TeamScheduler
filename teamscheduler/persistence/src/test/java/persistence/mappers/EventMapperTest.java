/* (C)2024 */
package persistence.mappers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import core.models.Event;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class EventMapperTest {

    private EventMapper eventMapper;

    @BeforeEach
    public void setUp() {
        eventMapper = new EventMapper();
    }

    @Test
    public void testToJsonAndFromJsonSingleEvent() throws IOException {
        Event event =
                new Event(
                        "Meeting",
                        LocalDateTime.of(2024, 10, 20, 10, 0),
                        LocalDateTime.of(2024, 10, 20, 12, 0));

        String json = eventMapper.toJson(event);
        Event deserializedEvent = eventMapper.fromJsonSingle(json);

        assertEquals(event.getEventName(), deserializedEvent.getEventName());
    }

    @Test
    public void testToJsonAndFromJsonList() throws IOException {
        List<Event> events =
                List.of(
                        new Event(
                                "Meeting",
                                LocalDateTime.of(2024, 10, 20, 10, 0),
                                LocalDateTime.of(2024, 10, 20, 12, 0)));

        String json = eventMapper.toJson(events);
        List<Event> deserializedEvents = eventMapper.fromJson(json);

        assertEquals(events.size(), deserializedEvents.size());
        assertEquals(events.get(0).getEventName(), deserializedEvents.get(0).getEventName());
    }
}

package teamscheduler.persistence.mappers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import teamscheduler.domain.models.Event;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MapEventImplTest {

    private MapEventImpl mapEventImpl;

    @BeforeEach
    public void setUp() {
        mapEventImpl = new MapEventImpl();
    }

    @Test
    public void testToJsonAndFromJsonSingleEvent() throws IOException {
        Event event = new Event("Meeting", LocalDateTime.of(2024, 10, 20, 10, 0), LocalDateTime.of(2024, 10, 20, 12, 0));

        String json = mapEventImpl.toJson(event);
        Event deserializedEvent = mapEventImpl.fromJsonSingle(json);

        assertEquals(event.getEventName(), deserializedEvent.getEventName());
    }

    @Test
    public void testToJsonAndFromJsonList() throws IOException {
        List<Event> events = List.of(
            new Event("Meeting", LocalDateTime.of(2024, 10, 20, 10, 0), LocalDateTime.of(2024, 10, 20, 12, 0))
        );

        String json = mapEventImpl.toJson(events);
        List<Event> deserializedEvents = mapEventImpl.fromJson(json);

        assertEquals(events.size(), deserializedEvents.size());
        assertEquals(events.get(0).getEventName(), deserializedEvents.get(0).getEventName());
    }
}

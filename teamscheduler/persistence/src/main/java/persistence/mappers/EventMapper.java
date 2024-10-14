package persistence.mappers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import core.models.Event;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class EventMapper {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    // Formatter without seconds
    private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

    static {
        JavaTimeModule javaTimeModule = new JavaTimeModule();

        // Serializer and deserializer using only hours and minutes
        javaTimeModule.addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer(dateTimeFormatter));
        javaTimeModule.addSerializer(LocalDateTime.class, new LocalDateTimeSerializer(dateTimeFormatter));

        objectMapper.registerModule(javaTimeModule);
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    // Serialize a list of events to JSON
    public static String toJson(List<Event> events) throws IOException {
        return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(events);
    }

    // Deserialize a list of events from JSON
    public static List<Event> fromJson(String json) throws IOException {
        return objectMapper.readValue(json,
                objectMapper.getTypeFactory().constructCollectionType(List.class, Event.class));
    }

    // Serialize a single event to JSON
    public static String toJson(Event event) throws IOException {
        return objectMapper.writeValueAsString(event);
    }

    // Deserialize a single event from JSON
    public static Event fromJsonSingle(String json) throws IOException {
        return objectMapper.readValue(json, Event.class);
    }
}

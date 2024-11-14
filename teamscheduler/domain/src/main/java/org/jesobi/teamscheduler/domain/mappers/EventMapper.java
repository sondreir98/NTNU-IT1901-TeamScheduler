package org.jesobi.teamscheduler.domain.mappers;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.jesobi.teamscheduler.domain.models.Event;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * Utility class to map between Event objects and JSON strings/files for persistence.
 */
public class EventMapper {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    static {
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.configure(com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false); // Serialize as ISO-8601
    }

    /**
     * Converts a list of Event objects to a JSON string.
     *
     * @param events the list of events to convert
     * @return the JSON representation of the events
     * @throws IOException if conversion fails
     */
    public String toJson(List<Event> events) throws IOException {
        return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(events);
    }

    /**
     * Converts a JSON string to a list of Event objects.
     *
     * @param json the JSON string representing events
     * @return a list of Event objects
     * @throws IOException if conversion fails
     */
    public List<Event> fromJson(String json) throws IOException {
        return objectMapper.readValue(json, new TypeReference<List<Event>>() {});
    }

    /**
     * Converts a single Event object to a JSON string.
     *
     * @param event the event to convert
     * @return the JSON representation of the event
     * @throws IOException if conversion fails
     */
    public String toJson(Event event) throws IOException {
        return objectMapper.writeValueAsString(event);
    }

    /**
     * Converts a JSON string to a single Event object.
     *
     * @param json the JSON string representing an event
     * @return the Event object
     * @throws IOException if conversion fails
     */
    public Event fromJsonSingle(String json) throws IOException {
        return objectMapper.readValue(json, Event.class);
    }

    /**
     * Reads a list of Event objects from a JSON file.
     *
     * @param file the JSON file to read from
     * @return the list of Event objects
     * @throws IOException if reading fails
     */
    public List<Event> fromJson(File file) throws IOException {
        return objectMapper.readValue(file, new TypeReference<List<Event>>() {});
    }

    /**
     * Writes a list of Event objects to a JSON file.
     *
     * @param events the list of events to write
     * @param file the file to write to
     * @throws IOException if writing fails
     */
    public void toJson(List<Event> events, File file) throws IOException {
        objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, events);
    }
}

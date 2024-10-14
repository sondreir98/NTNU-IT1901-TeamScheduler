package persistence.mappers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import core.models.Event;
//import core.services.Mapper;

import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import core.models.Event;

/**
 * This class is currently not in use.
 * We can use this in the future when we want to decouple the persistence layer
 * from the core layer.
 * 
 * A utility class to map between Event objects and JSON strings for
 * persistence.
 * This class can be used to convert Event objects to JSON strings and vice
 * versa.
 * It uses the Jackson library to perform the conversion.
 * 
 */
public class EventMapper {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    static {
        objectMapper.registerModule(new JavaTimeModule()); // Registrer JavaTimeModule for LocalDateTime-støtte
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
        return objectMapper.readValue(json,
                objectMapper.getTypeFactory().constructCollectionType(List.class, Event.class));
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
}

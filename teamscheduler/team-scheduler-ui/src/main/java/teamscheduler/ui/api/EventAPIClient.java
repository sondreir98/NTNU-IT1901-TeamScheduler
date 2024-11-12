package teamscheduler.ui.api;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import teamscheduler.domain.models.Event;

public class EventAPIClient {

    private static final String BASE_URL = "http://localhost:8080/api/events";
    private final HttpClient client;
    private final ObjectMapper objectMapper;

    public EventAPIClient() {
    this.client = HttpClient.newHttpClient();
    this.objectMapper = new ObjectMapper();
    this.objectMapper.registerModule(new JavaTimeModule()); // Add JavaTimeModule support
}

    // Get all events
    public List<Event> getAllEvents() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI(BASE_URL))
            .GET()
            .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return objectMapper.readValue(response.body(),
                TypeFactory.defaultInstance().constructCollectionType(List.class, Event.class));
    }

    // Add a new event
    public Event addEvent(Event event) throws Exception {
        String jsonEvent = objectMapper.writeValueAsString(event);
        HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI(BASE_URL))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(jsonEvent, StandardCharsets.UTF_8))
            .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return objectMapper.readValue(response.body(), Event.class);
    }

    public void deleteEvent(String eventId) throws Exception {
        System.out.println("Deleting event with ID: " + eventId);
        String encodedId = java.net.URLEncoder.encode(eventId, StandardCharsets.UTF_8);
        HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI(BASE_URL + "/" + encodedId))
            .DELETE()
            .build();
    
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("DELETE request: " + request.uri());
        System.out.println("DELETE response status code: " + response.statusCode());
        System.out.println("DELETE response body: " + response.body());
    }

    public Event updateEvent(String eventId, Event updatedEvent) throws Exception {
        String jsonEvent = objectMapper.writeValueAsString(updatedEvent);
        HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI(BASE_URL + "/" + eventId))
            .header("Content-Type", "application/json")
            .PUT(HttpRequest.BodyPublishers.ofString(jsonEvent, StandardCharsets.UTF_8))
            .build();
    
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return objectMapper.readValue(response.body(), Event.class);
    }

    public List<Event> loadEventsFromFile(File file) throws IOException {
    System.out.println("Reading events from file: " + file.getAbsolutePath()); // Debug
    ObjectMapper mapper = new ObjectMapper();
    mapper.registerModule(new JavaTimeModule()); // Support LocalDateTime
    List<Event> events = mapper.readValue(file, new TypeReference<List<Event>>() {});
    System.out.println("Parsed events from file: " + events); // Debug
    return events;
}

// Clear all events
public void clearEvents() throws Exception {
    HttpRequest request = HttpRequest.newBuilder()
        .uri(new URI(BASE_URL)) // Sending DELETE request to the base URL clears all events
        .DELETE()
        .build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
    System.out.println("Clear events response: " + response.body());
}
    

    // Add more methods as needed
}


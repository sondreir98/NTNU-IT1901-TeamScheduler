package jesobi.teamscheduler.restapi;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import teamscheduler.domain.models.Event;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class EventAPIClient {

    private static final String BASE_URL = "http://localhost:8080/api/events";
    private final HttpClient client;
    private final ObjectMapper objectMapper;

    public EventAPIClient() {
    this.client = HttpClient.newHttpClient();
    this.objectMapper = new ObjectMapper();
    this.objectMapper.registerModule(new JavaTimeModule()); // Add JavaTimeModule support
    this.objectMapper.configure(com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false); // Serialize as ISO-8601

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
        // Convert the updated event to JSON
        String jsonEvent = objectMapper.writeValueAsString(updatedEvent);
    
        // Log the request body for debugging
        System.out.println("Update request body: " + jsonEvent);
    
        // Create the HTTP PUT request
        HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI(BASE_URL + "/" + eventId))
            .header("Content-Type", "application/json")
            .PUT(HttpRequest.BodyPublishers.ofString(jsonEvent, StandardCharsets.UTF_8))
            .build();
    
        // Send the request and get the response
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
    
        // Log the response for debugging
        System.out.println("Update response body: " + response.body());
    
        // Handle non-200 responses
        if (response.statusCode() != 200) {
            System.err.println("Server returned error: " + response.body());
            throw new RuntimeException("Update failed with status " + response.statusCode() + ": " + response.body());
        }
    
        // Deserialize and return the updated event
        return objectMapper.readerFor(Event.class).readValue(response.body());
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


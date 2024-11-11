package teamscheduler.ui.api;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;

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
        HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI(BASE_URL + "/" + eventId))
            .DELETE()
            .build();
    
        client.send(request, HttpResponse.BodyHandlers.ofString());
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
    

    // Add more methods as needed
}


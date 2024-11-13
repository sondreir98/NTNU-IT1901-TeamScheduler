package jesobi.teamscheduler.restapi;

import teamscheduler.domain.mappers.EventMapper;
import teamscheduler.domain.models.Event;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class EventAPIClient {

    private static final String BASE_URL = "http://localhost:8080/api/events";
    private final HttpClient client;
    private final EventMapper eventMapper;

    public EventAPIClient() {
        this.client = HttpClient.newHttpClient();
        this.eventMapper = new EventMapper();
    }

    public List<Event> getAllEvents() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI(BASE_URL))
            .GET()
            .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return eventMapper.fromJson(response.body());
    }

    public Event addEvent(Event event) throws Exception {
        String jsonEvent = eventMapper.toJson(event);
        HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI(BASE_URL))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(jsonEvent, StandardCharsets.UTF_8))
            .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return eventMapper.fromJsonSingle(response.body());
    }

    public void deleteEvent(String eventId) throws Exception {
        System.out.println("Deleting event with ID: " + eventId);
        String encodedId = URLEncoder.encode(eventId, StandardCharsets.UTF_8);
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
        String jsonEvent = eventMapper.toJson(updatedEvent);

        // TODO: add logger for debugging
        System.out.println("Update request body: " + jsonEvent);

        HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI(BASE_URL + "/" + eventId))
            .header("Content-Type", "application/json")
            .PUT(HttpRequest.BodyPublishers.ofString(jsonEvent, StandardCharsets.UTF_8))
            .build();

        // Send the request and get the response
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        // TODO: add logger for debugging
        System.out.println("Update response body: " + response.body());


        if (response.statusCode() != 200) {
            System.err.println("Server returned error: " + response.body());
            throw new RuntimeException("Update failed with status " + response.statusCode() + ": " + response.body());
        }

        return eventMapper.fromJsonSingle(response.body());
    }

    public List<Event> loadEventsFromFile(File file) throws IOException {
        System.out.println("Reading events from file: " + file.getAbsolutePath()); // Debug
        List<Event> events = eventMapper.fromJson(file);
        System.out.println("Parsed events from file: " + events); // Debug
        return events;
    }


    public void clearEvents() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI(BASE_URL)) // Sending DELETE request to the base URL clears all events
            .DELETE()
            .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("Clear events response: " + response.body());
    }
}

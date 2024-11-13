package org.jesobi.teamscheduler.restapi.client;

import org.jesobi.teamscheduler.domain.mappers.EventMapper;
import org.jesobi.teamscheduler.domain.models.Event;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * A client for interacting with the Event REST API.
 * This class provides methods to perform CRUD operations on Event resources
 * via HTTP requests to the server.
 */
public class EventAPIClient {

    private static final String BASE_URL = "http://localhost:8080/api/events";
    private final HttpClient client;
    private final EventMapper eventMapper;

    /**
     * Constructs a new EventAPIClient.
     * Initializes the HTTP client and the EventMapper for JSON serialization/deserialization.
     */
    public EventAPIClient() {
        this.client = HttpClient.newHttpClient();
        this.eventMapper = new EventMapper();
    }

    /**
     * Retrieves all events from the server.
     *
     * @return a list of Event objects retrieved from the server
     * @throws Exception if an error occurs during the HTTP request or JSON processing
     */
    public List<Event> getAllEvents() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI(BASE_URL))
            .GET()
            .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return eventMapper.fromJson(response.body());
    }

    /**
     * Adds a new event to the server.
     *
     * @param event the Event object to add
     * @return the Event object returned by the server (may include additional information like generated ID)
     * @throws Exception if an error occurs during the HTTP request or JSON processing
     */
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

    /**
     * Deletes an event from the server by its ID.
     *
     * @param eventId the ID of the event to delete
     * @throws Exception if an error occurs during the HTTP request
     */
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

    /**
     * Updates an existing event on the server.
     *
     * @param eventId      the ID of the event to update
     * @param updatedEvent the Event object containing updated information
     * @return the updated Event object returned by the server
     * @throws Exception if an error occurs during the HTTP request or JSON processing
     */
    public Event updateEvent(String eventId, Event updatedEvent) throws Exception {
        String jsonEvent = eventMapper.toJson(updatedEvent);

        // TODO: add logger for debugging
        System.out.println("Update request body: " + jsonEvent);

        HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI(BASE_URL + "/" + eventId))
            .header("Content-Type", "application/json")
            .PUT(HttpRequest.BodyPublishers.ofString(jsonEvent, StandardCharsets.UTF_8))
            .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        // TODO: add logger for debugging
        System.out.println("Update response body: " + response.body());

        if (response.statusCode() != 200) {
            System.err.println("Server returned error: " + response.body());
            throw new RuntimeException("Update failed with status " + response.statusCode() + ": " + response.body());
        }

        return eventMapper.fromJsonSingle(response.body());
    }

    /**
     * Loads events from a JSON file.
     *
     * @param file the JSON file containing event data
     * @return a list of Event objects read from the file
     * @throws IOException if an error occurs during file reading or JSON processing
     */
    public List<Event> loadEventsFromFile(File file) throws IOException {
        System.out.println("Reading events from file: " + file.getAbsolutePath()); // Debug
        List<Event> events = eventMapper.fromJson(file);
        System.out.println("Parsed events from file: " + events); // Debug
        return events;
    }

    /**
     * Clears all events from the server.
     *
     * @throws Exception if an error occurs during the HTTP request
     */
    public void clearEvents() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI(BASE_URL)) // Sending DELETE request to the base URL clears all events
            .DELETE()
            .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("Clear events response: " + response.body());
    }
}

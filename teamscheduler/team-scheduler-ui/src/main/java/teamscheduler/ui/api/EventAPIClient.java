// In teamscheduler/ui/dataaccess/EventAPIClient.java
package teamscheduler.ui.api;

import teamscheduler.domain.models.Event;
import teamscheduler.domain.services.IMapEventService;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class EventAPIClient {

    private static final String BASE_URL = "http://localhost:8080/api/events";
    private final HttpClient client;
    private final IMapEventService mapEventService;


    public EventAPIClient(IMapEventService mapEventService) {
        this.client = HttpClient.newHttpClient();
        this.mapEventService = mapEventService;
    }

    // Get all events
    public List<Event> getAllEvents() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI(BASE_URL))
            .GET()
            .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return mapEventService.fromJson(response.body());
    }

    public Event addEvent(Event event) throws Exception {
        String jsonEvent = mapEventService.toJson(event);
        HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI(BASE_URL))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(jsonEvent, StandardCharsets.UTF_8))
            .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return mapEventService.fromJsonSingle(response.body());
    }

    public void deleteEvent(String eventId) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI(BASE_URL + "/" + eventId))
            .DELETE()
            .build();

        client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    public Event updateEvent(String eventId, Event updatedEvent) throws Exception {
        String jsonEvent = mapEventService.toJson(updatedEvent);
        HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI(BASE_URL + "/" + eventId))
            .header("Content-Type", "application/json")
            .PUT(HttpRequest.BodyPublishers.ofString(jsonEvent, StandardCharsets.UTF_8))
            .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return mapEventService.fromJsonSingle(response.body());
    }
}

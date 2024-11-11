package teamscheduler.data;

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
  private final IMapEventService mapper;

  public EventAPIClient(IMapEventService mapper) {
    this.client = HttpClient.newHttpClient();
    this.mapper = mapper;
  }

  // Get all events
  public List<Event> getAllEvents() throws Exception {
    HttpRequest request = HttpRequest.newBuilder()
        .uri(new URI(BASE_URL))
        .GET()
        .build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
    return mapper.fromJson(response.body());
  }

  // Add a new event
  public void addEvent(Event event) throws Exception {
    String jsonEvent = mapper.toJson(event);
    HttpRequest request = HttpRequest.newBuilder()
        .uri(new URI(BASE_URL))
        .header("Content-Type", "application/json")
        .POST(HttpRequest.BodyPublishers.ofString(jsonEvent, StandardCharsets.UTF_8))
        .build();
  }

  public void deleteEvent(String eventId) throws Exception {
    HttpRequest request = HttpRequest.newBuilder()
        .uri(new URI(BASE_URL + "/" + eventId))
        .DELETE()
        .build();

    client.send(request, HttpResponse.BodyHandlers.ofString());
  }

  public void updateEvent(String eventId, Event updatedEvent) throws Exception {
    String jsonEvent = mapper.toJson(updatedEvent);
    HttpRequest request = HttpRequest.newBuilder()
        .uri(new URI(BASE_URL + "/" + eventId))
        .header("Content-Type", "application/json")
        .PUT(HttpRequest.BodyPublishers.ofString(jsonEvent, StandardCharsets.UTF_8))
        .build();

    client.send(request, HttpResponse.BodyHandlers.ofString());

  }
}


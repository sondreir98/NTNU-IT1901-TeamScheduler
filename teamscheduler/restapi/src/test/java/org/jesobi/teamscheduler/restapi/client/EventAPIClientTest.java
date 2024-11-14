// package org.jesobi.teamscheduler.restapi.client;

// import org.jesobi.teamscheduler.domain.mappers.EventMapper;
// import org.jesobi.teamscheduler.domain.models.Event;
// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;
// import org.mockito.Mock;
// import org.mockito.MockitoAnnotations;

// import java.net.http.HttpClient;
// import java.net.http.HttpRequest;
// import java.net.http.HttpResponse;
// import java.time.LocalDateTime;
// import java.util.List;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.mockito.ArgumentMatchers.any;
// import static org.mockito.Mockito.*;

// class EventAPIClientTest {

//     private EventAPIClient eventAPIClient;

//     @Mock
//     private HttpClient mockHttpClient;

//     @Mock
//     private HttpResponse<String> mockHttpResponse;

//     @Mock
//     private EventMapper mockEventMapper;

//     @BeforeEach
//     void setUp() {
//         MockitoAnnotations.openMocks(this);

//         // Mock the EventAPIClient internals
//         eventAPIClient = spy(new EventAPIClient());
//         doReturn(mockHttpClient).when(eventAPIClient).getClient();
//         doReturn(mockEventMapper).when(eventAPIClient).getEventMapper();
//     }

//     @Test
//     void testGetAllEvents() throws Exception {
//         // Arrange
//         String jsonResponse = "[{\"id\":\"123\",\"eventName\":\"Test Event\"}]";
//         List<Event> mockEvents = List.of(new Event("Test Event", LocalDateTime.now(), LocalDateTime.now().plusHours(1)));

//         when(mockHttpResponse.body()).thenReturn(jsonResponse);
//         when(mockHttpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class))).thenReturn(mockHttpResponse);
//         when(mockEventMapper.fromJson(jsonResponse)).thenReturn(mockEvents);

//         // Act
//         List<Event> events = eventAPIClient.getAllEvents();

//         // Assert
//         assertEquals(1, events.size());
//         assertEquals("Test Event", events.get(0).getEventName());
//         verify(mockHttpClient, times(1)).send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class));
//     }

//     @Test
//     void testAddEvent() throws Exception {
//         // Arrange
//         Event testEvent = new Event("New Event", LocalDateTime.now(), LocalDateTime.now().plusHours(2));
//         String jsonRequest = "{\"eventName\":\"New Event\"}";
//         String jsonResponse = "{\"id\":\"123\",\"eventName\":\"New Event\"}";
//         Event mockResponseEvent = new Event("New Event", LocalDateTime.now(), LocalDateTime.now().plusHours(2));
//         mockResponseEvent.setId("123");

//         when(mockEventMapper.toJson(testEvent)).thenReturn(jsonRequest);
//         when(mockHttpResponse.body()).thenReturn(jsonResponse);
//         when(mockHttpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class))).thenReturn(mockHttpResponse);
//         when(mockEventMapper.fromJsonSingle(jsonResponse)).thenReturn(mockResponseEvent);

//         // Act
//         Event result = eventAPIClient.addEvent(testEvent);

//         // Assert
//         assertEquals("123", result.getId());
//         verify(mockHttpClient, times(1)).send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class));
//     }

//     @Test
//     void testDeleteEvent() throws Exception {
//         // Arrange
//         String eventId = "123";
//         when(mockHttpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class))).thenReturn(mockHttpResponse);
//         when(mockHttpResponse.statusCode()).thenReturn(200);

//         // Act
//         eventAPIClient.deleteEvent(eventId);

//         // Assert
//         verify(mockHttpClient, times(1)).send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class));
//     }

//     @Test
//     void testUpdateEvent() throws Exception {
//         // Arrange
//         String eventId = "123";
//         Event updatedEvent = new Event("Updated Event", LocalDateTime.now(), LocalDateTime.now().plusHours(3));
//         String jsonRequest = "{\"eventName\":\"Updated Event\"}";
//         String jsonResponse = "{\"id\":\"123\",\"eventName\":\"Updated Event\"}";
//         Event mockResponseEvent = new Event("Updated Event", LocalDateTime.now(), LocalDateTime.now().plusHours(3));
//         mockResponseEvent.setId("123");

//         when(mockEventMapper.toJson(updatedEvent)).thenReturn(jsonRequest);
//         when(mockHttpResponse.body()).thenReturn(jsonResponse);
//         when(mockHttpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class))).thenReturn(mockHttpResponse);
//         when(mockEventMapper.fromJsonSingle(jsonResponse)).thenReturn(mockResponseEvent);

//         // Act
//         Event result = eventAPIClient.updateEvent(eventId, updatedEvent);

//         // Assert
//         assertEquals("Updated Event", result.getEventName());
//         verify(mockHttpClient, times(1)).send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class));
//     }

//     @Test
//     void testClearEvents() throws Exception {
//         // Arrange
//         when(mockHttpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class))).thenReturn(mockHttpResponse);
//         when(mockHttpResponse.statusCode()).thenReturn(200);

//         // Act
//         eventAPIClient.clearEvents();

//         // Assert
//         verify(mockHttpClient, times(1)).send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class));
//     }
// }

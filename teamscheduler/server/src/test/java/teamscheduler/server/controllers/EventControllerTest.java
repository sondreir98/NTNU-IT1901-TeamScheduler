package teamscheduler.server.controllers;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import teamscheduler.domain.models.Event;
import teamscheduler.server.services.EventService;

@WebMvcTest(EventController.class)
public class EventControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EventService eventService;

    private ObjectMapper mapper;

    @BeforeEach
    public void setup() {
        // Initialize ObjectMapper with JavaTimeModule for proper date/time serialization
        mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
    }

    @Test
    public void testObjectMapperSerializationForEvent() throws Exception {
        Event event = new Event("Meeting", LocalDateTime.now(), LocalDateTime.now().plusHours(1));
        event.setId("test-id");

        // Serialize Event instance to JSON
        String json = mapper.writeValueAsString(event);

        System.out.println("Standalone Serialized Event JSON: " + json);

        // Assert that "id" is included in the JSON output
        assertTrue(json.contains("\"id\":\"test-id\""), "Serialized JSON should include the 'id' field with value 'test-id'");
    }

    @Test
public void testGetAllEvents() throws Exception {
    // Arrange: Mock data setup
    Event event = new Event("Meeting", LocalDateTime.now(), LocalDateTime.now().plusHours(1));
    event.setId("test-id"); // Set a mock ID
    when(eventService.getAllEvents()).thenReturn(List.of(event));

    // Act: Perform the request and capture the response
    var result = mockMvc.perform(get("/api/events")
            .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andReturn();

    // Log the raw response content for debugging
    String responseBody = result.getResponse().getContentAsString();
    System.out.println("MockMvc Response Body: " + responseBody);

    // Assert: Check that the response contains the expected fields
    mockMvc.perform(get("/api/events")
            .contentType(MediaType.APPLICATION_JSON))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$[0].id").value("test-id"))
           .andExpect(jsonPath("$[0].eventName").value("Meeting"));
}

    @Test
    public void testAddEvent() throws Exception {
        Event newEvent = new Event("Conference", LocalDateTime.now(), LocalDateTime.now().plusHours(2));
        newEvent.setId("conference-id");
        when(eventService.addEvent(any(Event.class))).thenReturn(newEvent);

        mockMvc.perform(post("/api/events")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(newEvent)))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.id").value("conference-id"))
               .andExpect(jsonPath("$.eventName").value("Conference"));
    }
}

package org.jesobi.teamscheduler.server.controllers;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.jesobi.teamscheduler.domain.models.Event;
import org.jesobi.teamscheduler.server.services.EventService;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class EventControllerTest {

    private EventController eventController;
    private EventService mockEventService;

    @BeforeEach
    void setUp() {
        mockEventService = mock(EventService.class);
        eventController = new EventController();
        eventController.eventService = mockEventService; // Direct injection for testing
    }

    @Test
    void testGetAllEvents() {
        List<Event> mockEvents = new ArrayList<>();
        mockEvents.add(new Event("Meeting", LocalDateTime.now(), LocalDateTime.now().plusHours(1)));

        when(mockEventService.getAllEvents()).thenReturn(mockEvents);

        List<Event> events = eventController.getAllEvents(null, null, null);

        assertEquals(1, events.size(), "Should return all events");
        verify(mockEventService, times(1)).getAllEvents();
    }

    @Test
    void testAddEvent() {
        Event event = new Event("Meeting", LocalDateTime.now(), LocalDateTime.now().plusHours(1));
        when(mockEventService.addEvent(event)).thenReturn(event);

        Event result = eventController.addEvent(event);

        assertEquals(event, result, "Added event should match the input event");
        verify(mockEventService, times(1)).addEvent(event);
    }

    @Test
    void testRemoveEvent() {
        eventController.removeEvent("123");

        verify(mockEventService, times(1)).removeEventById("123");
    }

    @Test
    void testClearEvents() {
        eventController.clearEvents();

        verify(mockEventService, times(1)).clearEvents();
    }

    @Test
    void testUpdateEvent() {
        Event event = new Event("Meeting", LocalDateTime.now(), LocalDateTime.now().plusHours(1));
        event.setId("123");
        when(mockEventService.updateEvent(eq("123"), any(Event.class))).thenReturn(event);

        Event result = eventController.updateEvent("123", event);

        assertEquals(event, result, "Updated event should match the return value");
        verify(mockEventService, times(1)).updateEvent(eq("123"), eq(event));
    }
}

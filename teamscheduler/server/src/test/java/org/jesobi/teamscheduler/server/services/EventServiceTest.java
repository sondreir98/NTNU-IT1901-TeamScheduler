package org.jesobi.teamscheduler.server.services;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.jesobi.teamscheduler.domain.managers.SchedulerManager;
import org.jesobi.teamscheduler.domain.models.Event;
import org.jesobi.teamscheduler.domain.services.StorageService;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;

class EventServiceTest {

    @Mock
    private SchedulerManager schedulerManager;

    @Mock
    private StorageService storageService;

    @InjectMocks
    private EventService eventService;

    private Event testEvent;

    @BeforeEach
    void setUp() {
        // Initialize mocks
        MockitoAnnotations.openMocks(this);

        // Create a test event
        testEvent = new Event("Test Event",
                LocalDateTime.of(2024, 10, 20, 10, 0),
                LocalDateTime.of(2024, 10, 20, 12, 0));
        testEvent.setId("123");

        // Manually inject the mock SchedulerManager into EventService
        eventService = new EventService(schedulerManager);
    }

    @Test
    void testGetAllEvents() {
        // Arrange
        List<Event> mockEvents = new ArrayList<>();
        mockEvents.add(testEvent);
        when(schedulerManager.getEvents()).thenReturn(mockEvents);

        // Act
        List<Event> events = eventService.getAllEvents();

        // Assert
        assertEquals(1, events.size());
        assertEquals(testEvent, events.get(0));
        verify(schedulerManager, times(1)).getEvents();
    }

    @Test
    void testGetEventById() {
        // Arrange
        List<Event> mockEvents = new ArrayList<>();
        mockEvents.add(testEvent);
        when(schedulerManager.getEvents()).thenReturn(mockEvents);

        // Act
        Event result = eventService.getEventById(0);

        // Assert
        assertNotNull(result);
        assertEquals(testEvent, result);
        verify(schedulerManager, times(1)).getEvents();
    }

    @Test
    void testAddEvent() {
        // Act
        eventService.addEvent(testEvent);

        // Assert
        verify(schedulerManager, times(1)).addEvent(testEvent);
    }

    @Test
    void testRemoveEventById() {
        // Arrange
        List<Event> mockEvents = new ArrayList<>();
        mockEvents.add(testEvent);
        when(schedulerManager.getEvents()).thenReturn(mockEvents);

        // Act
        eventService.removeEventById("123");

        // Assert
        verify(schedulerManager, times(1)).getEvents();
    }

    @Test
    void testClearEvents() {
        // Act
        eventService.clearEvents();

        // Assert
        verify(schedulerManager, times(1)).clearEvents();
    }

    @Test
    void testSaveEvents() throws IOException {
        // Act
        eventService.saveEvents();

        // Assert
        verify(schedulerManager, times(1)).saveEvents();
    }

    @Test
    void testLoadEvents() {
        // Act
        eventService.loadEvents();

        // Assert
        verify(schedulerManager, times(1)).loadEvents();
    }

    @Test
    void testUpdateEvent() {
        // Arrange
        List<Event> mockEvents = new ArrayList<>();
        mockEvents.add(testEvent);
        when(schedulerManager.getEvents()).thenReturn(mockEvents);

        Event updatedEvent = new Event("Updated Event",
                LocalDateTime.of(2024, 10, 21, 10, 0),
                LocalDateTime.of(2024, 10, 21, 12, 0));
        updatedEvent.setId("123");

        // Act
        Event result = eventService.updateEvent("123", updatedEvent);

        // Assert
        assertEquals("Updated Event", result.getEventName());
        verify(schedulerManager, times(1)).getEvents();
    }

    @Test
    void testGetEventsFiltered() {
        // Arrange
        List<Event> mockEvents = new ArrayList<>();
        mockEvents.add(testEvent);
        when(schedulerManager.getEvents()).thenReturn(mockEvents);

        // Act
        List<Event> filteredEvents = eventService.getEventsFiltered(null, LocalDate.of(2024, 10, 20), null);

        // Assert
        assertEquals(1, filteredEvents.size());
        verify(schedulerManager, times(1)).getEvents();
    }

    @Test
void testGetEventById_InvalidIndices() {
    // Arrange
    List<Event> mockEvents = new ArrayList<>();
    mockEvents.add(testEvent);
    when(schedulerManager.getEvents()).thenReturn(mockEvents);

    // Act & Assert
    assertNull(eventService.getEventById(-1)); // Negative index
    assertNull(eventService.getEventById(2)); // Out-of-bound index
    verify(schedulerManager, times(2)).getEvents();
}

@Test
void testRemoveEventById_NonExistentId() {
    // Arrange
    List<Event> mockEvents = new ArrayList<>();
    mockEvents.add(testEvent);
    when(schedulerManager.getEvents()).thenReturn(mockEvents);

    // Act
    eventService.removeEventById("nonexistent-id");

    // Assert
    verify(schedulerManager, times(1)).getEvents();
    // No other interactions expected since the ID doesn't exist
}

@Test
void testUpdateEvent_NonExistentId() {
    // Arrange
    List<Event> mockEvents = new ArrayList<>();
    mockEvents.add(testEvent);
    when(schedulerManager.getEvents()).thenReturn(mockEvents);

    Event updatedEvent = new Event("Updated Event",
            LocalDateTime.of(2024, 10, 21, 10, 0),
            LocalDateTime.of(2024, 10, 21, 12, 0));
    updatedEvent.setId("nonexistent-id");

    // Act & Assert
    Exception exception = assertThrows(IllegalArgumentException.class,
            () -> eventService.updateEvent("nonexistent-id", updatedEvent));
    assertEquals("Event with ID nonexistent-id not found", exception.getMessage());
    verify(schedulerManager, times(1)).getEvents();
}

@Test
void testGetEventsFiltered_ByLocation() {
    // Arrange
    Event eventWithLocation = new Event("Event with Location",
            LocalDateTime.of(2024, 10, 20, 10, 0),
            LocalDateTime.of(2024, 10, 20, 12, 0));
    eventWithLocation.setId("124");
    eventWithLocation.setLocation("Oslo");

    List<Event> mockEvents = new ArrayList<>();
    mockEvents.add(testEvent);
    mockEvents.add(eventWithLocation);
    when(schedulerManager.getEvents()).thenReturn(mockEvents);

    // Act
    List<Event> filteredEvents = eventService.getEventsFiltered("Oslo", null, null);

    // Assert
    assertEquals(1, filteredEvents.size());
    assertEquals(eventWithLocation, filteredEvents.get(0));
    verify(schedulerManager, times(1)).getEvents();
}

@Test
void testGetEventsFiltered_ByDate() {
    // Arrange
    List<Event> mockEvents = new ArrayList<>();
    mockEvents.add(testEvent);
    when(schedulerManager.getEvents()).thenReturn(mockEvents);

    // Act
    List<Event> filteredEvents = eventService.getEventsFiltered(null, LocalDate.of(2024, 10, 21), null);

    // Assert
    assertTrue(filteredEvents.isEmpty());
    verify(schedulerManager, times(1)).getEvents();
}

@Test
void testGetEventsFiltered_SortedByStartDate() {
    // Arrange
    Event earlierEvent = new Event("Earlier Event",
            LocalDateTime.of(2024, 10, 19, 8, 0),
            LocalDateTime.of(2024, 10, 19, 10, 0));
    earlierEvent.setId("125");

    List<Event> mockEvents = new ArrayList<>();
    mockEvents.add(testEvent);
    mockEvents.add(earlierEvent);
    when(schedulerManager.getEvents()).thenReturn(mockEvents);

    // Act
    List<Event> filteredEvents = eventService.getEventsFiltered(null, null, "startDate");

    // Assert
    assertEquals(2, filteredEvents.size());
    assertEquals(earlierEvent, filteredEvents.get(0)); // Sorted order
    verify(schedulerManager, times(1)).getEvents();
}

@Test
void testSaveEvents_ExceptionHandling() throws IOException {
    // Arrange
    doThrow(new IOException("Test Exception")).when(schedulerManager).saveEvents();

    // Act & Assert
    assertThrows(IOException.class, eventService::saveEvents);
    verify(schedulerManager, times(1)).saveEvents();
}

@Test
void testLoadEvents_VerifyCall() {
    // Act
    eventService.loadEvents();

    // Assert
    verify(schedulerManager, times(1)).loadEvents();
}

}

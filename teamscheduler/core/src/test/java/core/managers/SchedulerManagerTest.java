package core.managers;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import core.models.Event;
import core.services.StorageService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

class SchedulerManagerTest {

    private SchedulerManager schedulerManager;
    private StorageService storageServiceMock;

    @BeforeEach
    void setUp() {
        // Mock the storage service
        storageServiceMock = mock(StorageService.class);
        // Create a SchedulerManager instance using the mock (note: no longer passing 'loadFromFile' directly)
        schedulerManager = new SchedulerManager(storageServiceMock); 
    }

    @Test
    void testAddEvent() {
        // Create an Event with correct parameters
        Event event = new Event("Meeting", LocalDateTime.of(2024, 10, 15, 10, 0), LocalDateTime.of(2024, 10, 15, 12, 0));
        
        // Add event to scheduler
        schedulerManager.addEvent(event);
        
        // Verify the event was added
        assertTrue(schedulerManager.getEvents().contains(event));
    }

    @Test
    void testRemoveEvent() {
        // Create an Event with correct parameters
        Event event = new Event("Meeting", LocalDateTime.of(2024, 10, 15, 10, 0), LocalDateTime.of(2024, 10, 15, 12, 0));
        
        schedulerManager.addEvent(event);
        schedulerManager.removeEvent(event);
        assertFalse(schedulerManager.getEvents().contains(event));
    }

    @Test
    void testSyncWithStorage_SaveEvents() throws IOException {
        List<Event> events = new ArrayList<>();
        Event event = new Event("Meeting", LocalDateTime.of(2024, 10, 15, 10, 0), LocalDateTime.of(2024, 10, 15, 12, 0));
        events.add(event);
        
        // Add the event to the scheduler
        schedulerManager.addEvent(event);
        
        // Call syncWithStorage(false) to trigger saveEvents
        schedulerManager.syncWithStorage(false);

        // Verify that saveEvents was called on the mock storage service with the correct events
        verify(storageServiceMock).saveEvents(events);
    }

    @Test
    void testSyncWithStorage_LoadEvents() throws IOException {
        List<Event> events = new ArrayList<>();
        Event event = new Event("Meeting", LocalDateTime.of(2024, 10, 15, 10, 0), LocalDateTime.of(2024, 10, 15, 12, 0));
        events.add(event);

        // Set up the mock to return predefined events
        when(storageServiceMock.loadEvents()).thenReturn(events);

        // Call syncWithStorage(true) to trigger loadEvents
        schedulerManager.syncWithStorage(true);

        // Verify the events were loaded
        assertEquals(1, schedulerManager.getEvents().size());
        assertEquals("Meeting", schedulerManager.getEvents().get(0).getEventName());
        assertEquals(LocalDateTime.of(2024, 10, 15, 10, 0), schedulerManager.getEvents().get(0).getStartDateTime());
    }
}

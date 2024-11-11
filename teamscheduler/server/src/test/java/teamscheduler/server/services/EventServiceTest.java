package teamscheduler.server.services;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;

import teamscheduler.domain.managers.SchedulerManager;
import teamscheduler.domain.models.Event;
import teamscheduler.domain.services.StorageService;

public class EventServiceTest {

    private EventService eventService;
    private SchedulerManager schedulerManager;

    @BeforeEach
    public void setUp() {
        StorageService storageService = mock(StorageService.class);
        schedulerManager = new SchedulerManager(storageService);
        eventService = new EventService(storageService);
    }

    @Test
    public void testAddEvent() {
        Event event = new Event("Conference", LocalDateTime.now(), LocalDateTime.now().plusHours(1));
        eventService.addEvent(event);
        assertTrue(eventService.getAllEvents().contains(event));
    }

    

    // Add tests for remove, update, and save/load events
}

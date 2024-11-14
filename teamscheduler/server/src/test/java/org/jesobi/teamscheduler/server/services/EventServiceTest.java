package org.jesobi.teamscheduler.server.services;

import org.jesobi.teamscheduler.domain.managers.SchedulerManager;
import org.jesobi.teamscheduler.domain.models.Event;
import org.jesobi.teamscheduler.domain.services.StorageService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

public class EventServiceTest {

    private EventService eventService;

    @BeforeEach
    public void setUp() {
        StorageService storageService = mock(StorageService.class);
        SchedulerManager schedulerManager = new SchedulerManager(storageService);
        eventService = new EventService(storageService);
    }

    @Test
    public void testAddEvent() {
        Event event = new Event("Conference", LocalDateTime.now(), LocalDateTime.now().plusHours(1));
        eventService.addEvent(event);
        assertTrue(eventService.getAllEvents().contains(event));
    }
}

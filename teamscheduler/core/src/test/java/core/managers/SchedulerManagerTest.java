/* (C)2024 */
package core.managers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import core.models.Event;
import core.services.StorageService;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class SchedulerManagerTest {

    private SchedulerManager schedulerManager;
    private StorageService mockStorageService;

    @BeforeEach
    public void setUp() {
        mockStorageService = Mockito.mock(StorageService.class);
        schedulerManager =
                new SchedulerManager(mockStorageService, false); // Unngår å laste fra fil ved init
    }

    @Test
    public void testAddEvent() {
        Event event =
                new Event(
                        "Meeting",
                        LocalDateTime.of(2024, 10, 20, 10, 0),
                        LocalDateTime.of(2024, 10, 20, 12, 0));
        schedulerManager.addEvent(event);
        assertTrue(
                schedulerManager.getEvents().contains(event), "Event should be added to the list");
    }

    @Test
    public void testRemoveEvent() {
        Event event =
                new Event(
                        "Meeting",
                        LocalDateTime.of(2024, 10, 20, 10, 0),
                        LocalDateTime.of(2024, 10, 20, 12, 0));
        schedulerManager.addEvent(event);
        schedulerManager.removeEvent(event);
        assertFalse(
                schedulerManager.getEvents().contains(event),
                "Event should be removed from the list");
    }

    @Test
    public void testGetEvents() {
        Event event1 =
                new Event(
                        "Meeting",
                        LocalDateTime.of(2024, 10, 20, 10, 0),
                        LocalDateTime.of(2024, 10, 20, 12, 0));
        Event event2 =
                new Event(
                        "Workshop",
                        LocalDateTime.of(2024, 10, 22, 14, 0),
                        LocalDateTime.of(2024, 10, 22, 16, 0));
        schedulerManager.addEvent(event1);
        schedulerManager.addEvent(event2);

        List<Event> events = schedulerManager.getEvents();
        assertEquals(2, events.size(), "The list should contain two events");
        assertTrue(
                events.contains(event1) && events.contains(event2),
                "Both events should be in the list");
    }

    @Test
    public void testClearEvents() {
        Event event =
                new Event(
                        "Meeting",
                        LocalDateTime.of(2024, 10, 20, 10, 0),
                        LocalDateTime.of(2024, 10, 20, 12, 0));
        schedulerManager.addEvent(event);
        schedulerManager.clearEvents();
        assertTrue(schedulerManager.getEvents().isEmpty(), "Event list should be cleared");
    }

    @Test
    public void testSaveEvents() throws IOException {
        Event event =
                new Event(
                        "Meeting",
                        LocalDateTime.of(2024, 10, 20, 10, 0),
                        LocalDateTime.of(2024, 10, 20, 12, 0));
        schedulerManager.addEvent(event);
        schedulerManager.saveEvents();

        verify(mockStorageService, times(1)).saveEvents(schedulerManager.getEvents());
    }

    @Test
    public void testSaveEventsWithFilePath() throws IOException {
        Event event =
                new Event(
                        "Meeting",
                        LocalDateTime.of(2024, 10, 20, 10, 0),
                        LocalDateTime.of(2024, 10, 20, 12, 0));
        schedulerManager.addEvent(event);
        String filePath = "testfile.txt";
        schedulerManager.saveEvents(filePath);

        verify(mockStorageService, times(1)).saveEvents(schedulerManager.getEvents(), filePath);
    }

    @Test
    public void testLoadEvents() throws IOException {
        List<Event> mockEvents =
                List.of(
                        new Event(
                                "Meeting",
                                LocalDateTime.of(2024, 10, 20, 10, 0),
                                LocalDateTime.of(2024, 10, 20, 12, 0)),
                        new Event(
                                "Workshop",
                                LocalDateTime.of(2024, 10, 22, 14, 0),
                                LocalDateTime.of(2024, 10, 22, 16, 0)));
        when(mockStorageService.loadEvents()).thenReturn(mockEvents);

        schedulerManager.loadEvents();

        assertEquals(
                mockEvents, schedulerManager.getEvents(), "Loaded events should match mock events");
    }

    @Test
    public void testLoadEventsWithFilePath() throws IOException {
        List<Event> mockEvents =
                List.of(
                        new Event(
                                "Meeting",
                                LocalDateTime.of(2024, 10, 20, 10, 0),
                                LocalDateTime.of(2024, 10, 20, 12, 0)),
                        new Event(
                                "Workshop",
                                LocalDateTime.of(2024, 10, 22, 14, 0),
                                LocalDateTime.of(2024, 10, 22, 16, 0)));
        String filePath = "testfile.txt";
        when(mockStorageService.loadEvents(filePath)).thenReturn(mockEvents);

        schedulerManager.loadEvents(filePath);

        assertEquals(
                mockEvents, schedulerManager.getEvents(), "Loaded events should match mock events");
    }

    @Test
    public void testLoadEventsHandlesIOException() {
        try {
            when(mockStorageService.loadEvents()).thenThrow(new IOException("File not found"));
            schedulerManager.loadEvents();
            assertTrue(
                    schedulerManager.getEvents().isEmpty(),
                    "Events list should be empty if loading fails");
        } catch (IOException e) {
            fail("IOException should be handled within loadEvents() method");
        }
    }
}

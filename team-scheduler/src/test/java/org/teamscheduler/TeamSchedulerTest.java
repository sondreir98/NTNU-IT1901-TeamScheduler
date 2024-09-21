package org.teamscheduler;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class TeamSchedulerTest {

    @Test
    public void testAddEvent() {
        TeamScheduler scheduler = new TeamScheduler();
        Event event = new Event("Meeting", LocalDateTime.now(), LocalDateTime.now().plusHours(1));
        scheduler.addEvent(event);

        assertEquals(1, scheduler.getEvents().size());
        assertEquals(event, scheduler.getEvents().get(0));
    }

    @Test
    public void testRemoveEvent() {
        TeamScheduler scheduler = new TeamScheduler();
        Event event = new Event("Meeting", LocalDateTime.now(), LocalDateTime.now().plusHours(1));
        scheduler.addEvent(event);
        scheduler.removeEvent(event);

        assertEquals(0, scheduler.getEvents().size());
    }

    @Test
    public void testGetEvents() {
        TeamScheduler scheduler = new TeamScheduler();
        Event event1 = new Event("Meeting", LocalDateTime.now(), LocalDateTime.now().plusHours(1));
        Event event2 = new Event("Workshop", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(1));
        scheduler.addEvent(event1);
        scheduler.addEvent(event2);

        assertEquals(2, scheduler.getEvents().size());
        assertTrue(scheduler.getEvents().contains(event1));
        assertTrue(scheduler.getEvents().contains(event2));
    }
}

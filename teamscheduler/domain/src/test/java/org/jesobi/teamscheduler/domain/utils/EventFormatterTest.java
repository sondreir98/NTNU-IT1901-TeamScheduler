package org.jesobi.teamscheduler.domain.utils;

import java.time.LocalDateTime;

import org.jesobi.teamscheduler.domain.models.Event;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class EventFormatterTest {

    @Test
    void testPrettyPrintWithAllDetails() {
        // Arrange
        Event event = new Event("Meeting", 
                LocalDateTime.of(2024, 11, 13, 9, 0),
                LocalDateTime.of(2024, 11, 13, 10, 0));
        event.setDescription("Discuss project progress");
        event.setLocation("Conference Room");

        // Act
        String prettyPrint = EventFormatter.prettyPrint(event);

        // Assert
        assertTrue(prettyPrint.contains("Meeting"), "The event name should be included");
        assertTrue(prettyPrint.contains("13.11.24 - 13.11.24"), "The dates should be formatted correctly");
        assertTrue(prettyPrint.contains("Description: Discuss project progress"), "The description should be included");
        assertTrue(prettyPrint.contains("Location: Conference Room"), "The location should be included");
    }

    @Test
    void testPrettyPrintWithoutOptionalDetails() {
        // Arrange
        Event event = new Event("Workshop",
                LocalDateTime.of(2024, 12, 1, 14, 0),
                LocalDateTime.of(2024, 12, 1, 16, 0));

        // Act
        String prettyPrint = EventFormatter.prettyPrint(event);

        // Assert
        assertTrue(prettyPrint.contains("Workshop"), "The event name should be included");
        assertTrue(prettyPrint.contains("01.12.24 - 01.12.24"), "The dates should be formatted correctly");
        assertTrue(!prettyPrint.contains("Description:"), "The description should be absent when not provided");
        assertTrue(!prettyPrint.contains("Location:"), "The location should be absent when not provided");
    }
}

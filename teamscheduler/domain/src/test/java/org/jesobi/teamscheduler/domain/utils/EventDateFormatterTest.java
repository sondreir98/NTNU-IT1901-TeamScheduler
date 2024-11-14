package org.jesobi.teamscheduler.domain.utils;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EventDateFormatterTest {

    @Test
    void testFormat() {
        // Arrange
        LocalDateTime dateTime = LocalDateTime.of(2024, 11, 13, 14, 30);

        // Act
        String formattedDate = EventDateFormatter.format(dateTime);

        // Assert
        assertEquals("13.11.24", formattedDate, "The date should be formatted as dd.MM.yy");
    }
}

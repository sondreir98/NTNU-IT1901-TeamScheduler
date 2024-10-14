package ui.validators;

import java.time.LocalDateTime;
import java.time.Duration;

public class UiValidator {

    /**
     * Validates that the end time is at least 15 minutes after the start time.
     * 
     * @param startDateTime The start date and time.
     * @param endDateTime The end date and time.
     * @throws IllegalArgumentException if the end time is less than 15 minutes after the start time.
     */
    public static void validateEventTimes(LocalDateTime startDateTime, LocalDateTime endDateTime) throws IllegalArgumentException {
        Duration duration = Duration.between(startDateTime, endDateTime);

        // Min time gap is at least 15 minutes
        if (duration.toMinutes() < 15) {
            throw new IllegalArgumentException("End time must be at least 15 minutes after the start time.");
        }
    }
}

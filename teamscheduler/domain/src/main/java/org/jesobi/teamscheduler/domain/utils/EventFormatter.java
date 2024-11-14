package org.jesobi.teamscheduler.domain.utils;


import org.jesobi.teamscheduler.domain.models.Event;

/**
 * Utility class for formatting {@link Event} objects.
 * Provides methods to create a human-readable string representation of an event.
 */
public class EventFormatter {

  /**
   * Generates a formatted string representation of the specified {@link Event} object.
   * The format includes the event name, start and end date, optional description, and location.
   * Dates are formatted according to the {@link EventDateFormatter}.
   *
   * @param event the {@link Event} object to format
   * @return a formatted string representation of the event details
   */
  public static String prettyPrint(Event event) {
    StringBuilder sb = new StringBuilder();
    sb.append(event.getEventName()).append(": ").append("\n");
    sb.append(EventDateFormatter.format(event.getStartDateTime()))
        .append(" - ")
        .append(EventDateFormatter.format(event.getEndDateTime()))
        .append("\n");

    if (event.getDescription() != null && !event.getDescription().isBlank()) {
      sb.append("Description: ").append(event.getDescription()).append("\n");
    }
    if (event.getDescription() != null && !event.getLocation().isBlank()) {
      sb.append("Location: ").append(event.getLocation()).append("\n");
    }
    return sb.append("\n").toString();
  }
}

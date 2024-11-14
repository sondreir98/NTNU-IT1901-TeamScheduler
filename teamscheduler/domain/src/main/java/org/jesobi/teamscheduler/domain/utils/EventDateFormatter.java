package org.jesobi.teamscheduler.domain.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Static util function for formatting LocalDateTime to "DD.MM.YY" for display purposes
 */
public class EventDateFormatter {

  private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yy");

  public static String format(LocalDateTime dateTime) {
    return dateTime.format(DATE_FORMATTER);
  }
}

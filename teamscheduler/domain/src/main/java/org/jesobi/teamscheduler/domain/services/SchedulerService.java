package org.jesobi.teamscheduler.domain.services;

import org.jesobi.teamscheduler.domain.models.Event;

import java.io.IOException;
import java.util.List;

/**
 * Interface representing a scheduler service for managing events.
 * Provides methods to add, remove, retrieve, save, load, and clear events.
 */
public interface SchedulerService {

    /**
     * Adds an event to the scheduler.
     *
     * @param event the event to add
     */
    void addEvent(Event event);

    /**
     * Removes an event from the scheduler.
     *
     * @param event the event to remove
     */
    void removeEvent(Event event);

    /**
     * Retrieves a list of all events in the scheduler.
     *
     * @return a list of events
     */
    List<Event> getEvents();

    /**
     * Saves all events in the scheduler to a default location.
     *
     * @throws Exception if an error occurs while saving events
     */
    void saveEvents() throws Exception;

    /**
     * Saves all events in the scheduler to a specified file path.
     *
     * @param filePath the file path to save events
     * @throws IOException if an error occurs while writing to the file
     */
    void saveEvents(String filePath) throws IOException;

    /**
     * Clears all events from the scheduler.
     */
    void clearEvents();

    /**
     * Loads events into the scheduler from a default location.
     *
     * @throws Exception if an error occurs while loading events
     */
    void loadEvents() throws Exception;

    /**
     * Loads events into the scheduler from a specified file path.
     *
     * @param filePath the file path to load events from
     * @throws IOException if an error occurs while reading the file
     * @throws ClassNotFoundException if the class of a serialized object cannot be found
     */
    void loadEvents(String filePath) throws IOException, ClassNotFoundException;
}

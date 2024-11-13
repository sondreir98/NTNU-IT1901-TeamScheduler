package org.jesobi.teamscheduler.domain.services;

import org.jesobi.teamscheduler.domain.models.Event;

import java.io.IOException;
import java.util.List;

public interface StorageService {

     /**
     * Save events to a file
     * @param events List of events to save
     * @throws IOException if an I/O error occurs
     * Saves the events to the default file path.
     * @see #saveEvents(List, String)
     */
    void saveEvents(List<Event> events) throws IOException;

     /**
     * Save events to a file
     * @param events List of events to save
     * @param filePath Path to the file to save the events to
     */
    void saveEvents(List<Event> events, String filePath) throws IOException;


    /**
     * Load events from a file
     * @return List of events loaded from the file
     * @throws IOException if an I/O error occurs
     * Loads the events from the default file path.
     * @see #loadEvents(String)
     */
    List<Event> loadEvents() throws IOException;

     /**
     * Load events from a file
     * @param filePath Path to the file to load the events from
     * @return List of events loaded from the file
     * @throws IOException if an I/O error occurs
     */
    List<Event> loadEvents(String filePath) throws IOException;
}
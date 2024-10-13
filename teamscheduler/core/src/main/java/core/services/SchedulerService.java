//teamscheduler/core/src/main/java/core/SchedulerService.java
package core.services;

import java.util.List;

import core.models.Event;


 /**
 * Service for managing events.
 * Focuses only on adding, removing, clearing, and providing access to events.
 * @see Event
 * 
 * For saving and loading events, see {@link StorageService}.
 */
public interface SchedulerService {

    /**
     * Get the list of events
     * @return List of events
     */
    List<Event> getEvents();

    /**
     * Add an event to the list of events
     * @param event
     */
    void addEvent(Event event);

    /**
     * Remove an event from the list of events
     * @param event
     */
    void removeEvent(Event event);

    /**
     * Clear the list of events
     */
    void clearEvents();

    /**
     * Synchronize the list of events with the storage (load/save).
     * This method will leverage StorageService.
     */
    void syncWithStorage(boolean loadFromFile);

  
}

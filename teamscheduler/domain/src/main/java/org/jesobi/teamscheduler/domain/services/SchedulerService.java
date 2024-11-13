//teamscheduler/domain/src/main/java/domain/SchedulerService.java
package org.jesobi.teamscheduler.domain.services;

import org.jesobi.teamscheduler.domain.models.Event;

import java.io.IOException;
import java.util.List;

public interface SchedulerService {
    void addEvent(Event event);
    void removeEvent(Event event);
    List<Event> getEvents();
    void saveEvents() throws Exception;
    void saveEvents(String filePath) throws IOException;
    void clearEvents();
    void loadEvents() throws Exception;
    void loadEvents(String filePath) throws IOException, ClassNotFoundException;
}

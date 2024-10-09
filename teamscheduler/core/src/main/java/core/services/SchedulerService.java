//teamscheduler/core/src/main/java/core/SchedulerService.java
package core.services;

import java.io.IOException;
import java.util.List;

import core.models.Event;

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

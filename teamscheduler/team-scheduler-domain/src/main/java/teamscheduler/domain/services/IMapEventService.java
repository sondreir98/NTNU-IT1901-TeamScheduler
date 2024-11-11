// In teamscheduler/domain/services/IMapEventService.java
package teamscheduler.domain.services;

import teamscheduler.domain.models.Event;

import java.io.IOException;
import java.util.List;

public interface IMapEventService {
    String toJson(Event event) throws IOException;
    Event fromJsonSingle(String json) throws IOException;
    String toJson(List<Event> events) throws IOException;
    List<Event> fromJson(String json) throws IOException;
}

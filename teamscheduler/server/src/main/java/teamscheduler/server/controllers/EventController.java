package teamscheduler.server.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import teamscheduler.domain.models.Event;
import teamscheduler.domain.services.SchedulerService;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final SchedulerService schedulerService;

    @Autowired
    public EventController(SchedulerService schedulerService) {
        this.schedulerService = schedulerService;
    }

    @GetMapping
    public List<Event> getAllEvents() {
        return schedulerService.getEvents();
    }

    @GetMapping("/{id}")
    public Event getEventById(@PathVariable String id) {
        return schedulerService.getEvents().stream()
            .filter(event -> event.getId().equals(id))
            .findFirst()
            .orElse(null); // You might want to throw an exception here
    }

    @PostMapping
    public Event addEvent(@RequestBody Event event) {
        schedulerService.addEvent(event);
        return event;
    }

    @DeleteMapping("/{id}")
    public void deleteEvent(@PathVariable String id) {
        Event eventToRemove = schedulerService.getEvents().stream()
            .filter(event -> event.getId().equals(id))
            .findFirst()
            .orElse(null);

        if (eventToRemove != null) {
            schedulerService.removeEvent(eventToRemove);
        }
    }
}

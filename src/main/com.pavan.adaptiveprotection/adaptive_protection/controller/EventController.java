package adaptive_protection.controller;

import adaptive_protection.event.EventService;
import adaptive_protection.event.SystemEvent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("/events")
    public List<SystemEvent> getEvents() {
        return eventService.getEvents();
    }
}
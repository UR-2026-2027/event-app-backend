package pl.example.events.controller;

import pl.example.events.model.Event;
import pl.example.events.model.Organizer;
import pl.example.events.service.EventService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/organizers")
public class OrganizerController {

    private final EventService eventService;

    public OrganizerController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping
    public List<Organizer> getAllOrganizers() {
        System.out.println("Received request to get all organizers");
        return eventService.getAllOrganizers();
    }

    @GetMapping("/{organizerId}/events")
    public List<Event> getEventsByOrganizerId(@PathVariable int organizerId) {
        return eventService.getEventsByOrganizerId(organizerId);
    }
}

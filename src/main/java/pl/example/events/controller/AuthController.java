package pl.example.events.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.example.events.model.Creditentials;
import pl.example.events.model.Event;
import pl.example.events.model.Organizer;
import pl.example.events.service.EventService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/authenticate")
public class AuthController {

    private final EventService eventService;

    public AuthController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public ResponseEntity<Organizer> authenticate(@RequestBody Creditentials creditentials) {
        System.out.println("Received request to get all events");
        Optional<Organizer> organizerOptional = eventService.getOrganizerByLoginAndPassword(
                                creditentials.login(),
                                creditentials.password());
        if(organizerOptional.isPresent()) {
            return ResponseEntity.status(200).body(organizerOptional.get());
        }
        return ResponseEntity.status(401).build();

    }
}

package pl.example.events.service;

import pl.example.events.model.Event;
import pl.example.events.model.Organizer;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class EventService {

    private final List<Organizer> organizers = new ArrayList<>(List.of(
            new Organizer(
                    1,
                    "Pan Janusz",
                    "Organizator wykładów z informatyki",
                    "janusz@university.edu"
            ),
            new Organizer(
                    2,
                    "Pani Anna",
                    "Organizatorka wydarzeń naukowych",
                    "anna@university.edu"
            )
    ));

    private final List<Event> events = new ArrayList<>(List.of(
            new Event(
                    1,
                    "Wykład: Wprowadzenie do sztucznej inteligencji",
                    "Omówienie podstaw uczenia maszynowego oraz praktycznych zastosowań modeli językowych w projektach studenckich.",
                    "Pan Janusz",
                    1
            ),
            new Event(
                    2,
                    "Warsztaty programowania w Javie",
                    "Praktyczne warsztaty z programowania obiektowego.",
                    "Pan Janusz",
                    1
            ),
            new Event(
                    3,
                    "Spotkanie naukowe",
                    "Dyskusja o nowych kierunkach badań na uczelni.",
                    "Pani Anna",
                    2
            )
    ));

    public List<Event> getAllEvents() {
        return List.copyOf(events);
    }

    public List<Organizer> getAllOrganizers() {
        return List.copyOf(organizers);
    }

    public List<Event> getEventsByOrganizerId(int organizerId) {
        boolean organizerExists = organizers.stream()
                .anyMatch(organizer -> organizer.id() == organizerId);
        if (!organizerExists) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nie znaleziono organizatora o podanym ID");
        }

        return events.stream()
                .filter(event -> event.organizerId() == organizerId)
                .toList();
    }
}

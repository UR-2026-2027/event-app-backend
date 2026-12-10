package pl.example.events.service;

import pl.example.events.model.Event;
import pl.example.events.model.Organizer;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    private final List<Organizer> organizers = new ArrayList<>(List.of(
            new Organizer(
                    1,
                    "Pan Janusz",
                    "janusz",
                    "Organizator wykładów z informatyki",
                    "janusz@university.edu",
                    "janusz"
            ),
            new Organizer(
                    2,
                    "Pani Anna",
                    "ania",
                    "Organizatorka wydarzeń naukowych",
                    "anna@university.edu",
                    "ania"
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

    public Optional<Organizer> getOrganizerByLoginAndPassword(String login, String password) {
        return this.organizers.stream()
                .filter(o -> o.login().equals(login))
                .filter(o -> o.password().equals(password))
                .findFirst();
    }
}

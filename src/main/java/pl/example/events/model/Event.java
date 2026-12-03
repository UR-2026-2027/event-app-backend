package pl.example.events.model;

public record Event(
        int id,
        String title,
        String description,
        String organizer,
        int organizerId
) {
}

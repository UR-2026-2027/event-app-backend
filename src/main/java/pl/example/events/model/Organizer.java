package pl.example.events.model;

public record Organizer(
        int id,
        String name,
        String login,
        String description,
        String contact,
        String password
) {
}

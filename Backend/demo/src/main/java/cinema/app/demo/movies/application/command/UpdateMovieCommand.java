package cinema.app.demo.movies.application.command;

import java.util.UUID;

import cinema.app.demo.movies.domain.model.AgeRating;


public record UpdateMovieCommand(
    UUID id,
    String title,
    String description,
    int durationMinutes,
    String genre,
    AgeRating ageRating,
    String trailerUrl,
    String posterUrl,
    boolean active
){}
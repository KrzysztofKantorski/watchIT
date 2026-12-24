package cinema.app.demo.movies.application.command;

import java.util.Set;
import java.util.UUID;

import cinema.app.demo.movies.domain.model.AgeRating;



public record CreateMovieCommand(
    String title, 
    Set<UUID> genreIds,
    String description,
    int durationMinutes,
    AgeRating ageRating,
    String trailerUrl,
    String posterUrl
){}
package cinema.app.demo.movies.application.command;

import cinema.app.demo.movies.domain.model.AgeRating;



public record CreateMovieCommand(
    String title, 
    String description,
    int durationMinutes,
    AgeRating ageRating,
    String trailerUrl,
    String posterUrl
){}
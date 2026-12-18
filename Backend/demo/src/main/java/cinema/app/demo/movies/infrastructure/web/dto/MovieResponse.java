package cinema.app.demo.movies.infrastructure.web.dto;

import java.time.Instant;
import java.util.UUID;

import cinema.app.demo.movies.domain.model.AgeRating;
import cinema.app.demo.movies.domain.model.Movie;



public record MovieResponse (
    UUID id,
    String title,
    String description,
    int durationMinutes,
    String genre,
    AgeRating ageRating,
    String trailerUrl,
    String posterUrl,
    boolean active,
    Instant createdAt,
    Instant updatedAt
)
{
    public static MovieResponse fromDomain(Movie movie) 
    {
        return new MovieResponse(
            movie.getUuid(),
            movie.getTitle(),
            movie.getDescription(),
            movie.getDurationMinutes(),
            movie.getGenre(),
            movie.getAgeRating(),
            movie.getTrailerUrl(),
            movie.getPosterUrl(),
            movie.isActive(),
            movie.getCreatedAt(),
            movie.getUpdatedAt()
        );
    }
}

package cinema.app.demo.movies.infrastructure.web.dto.Response;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import cinema.app.demo.movies.domain.model.AgeRating;
import cinema.app.demo.movies.domain.model.Movie;



public record MovieResponse (
    UUID id,
    String title,
    List<GenreResponse> genres,
    String description,
    int durationMinutes,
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
        List<GenreResponse> genres = movie.getGenres().stream()
            .map(GenreResponse::fromDomain)
            .toList();

        return new MovieResponse(
            movie.getUuid(),
            movie.getTitle(),
            genres,
            movie.getDescription(),
            movie.getDurationMinutes(),
            movie.getAgeRating(),
            movie.getTrailerUrl(),
            movie.getPosterUrl(),
            movie.isActive(),
            movie.getCreatedAt(),
            movie.getUpdatedAt()
        );
    }
}

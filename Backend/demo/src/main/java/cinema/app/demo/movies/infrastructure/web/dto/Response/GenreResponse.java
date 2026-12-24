package cinema.app.demo.movies.infrastructure.web.dto.Response;

import java.util.UUID;

import cinema.app.demo.movies.domain.model.Genre;

public record GenreResponse(UUID id, String name)
{
    public static GenreResponse fromDomain(Genre genre) {
        return new GenreResponse(genre.getId(), genre.getName());
    }
}

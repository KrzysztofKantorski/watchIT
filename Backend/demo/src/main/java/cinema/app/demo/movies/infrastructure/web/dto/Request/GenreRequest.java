package cinema.app.demo.movies.infrastructure.web.dto.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record GenreRequest(
    @NotBlank(message = "Genre name is required")
    @Size(min = 3, max = 60, message = "Genre name must be between 3 and 60 characters")
    String name
)
{}

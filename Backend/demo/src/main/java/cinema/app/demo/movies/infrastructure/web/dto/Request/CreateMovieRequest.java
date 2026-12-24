package cinema.app.demo.movies.infrastructure.web.dto.Request;

import java.util.Set;
import java.util.UUID;

import cinema.app.demo.movies.domain.model.AgeRating;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateMovieRequest (

    
    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Incorrect movie title")
    String title,


    @NotEmpty(message = "At least one genre is required")
    Set<UUID> genreIds,

    @Size(max = 5000, message = "Incorrect movie description")
    String description,


    @Min(value = 1, message = "Duration must be at least 1 minute")
    @Max(value = 600, message = "Duration cannot exceed 600 minutes")
    int durationMinutes,

    
    @NotNull(message = "Age rating is required")
    AgeRating ageRating,


    @Size(max = 500, message = "Trailer URL must not exceed 500 characters")
    String trailerUrl,


    @Size(max = 500, message = "Poster URL must not exceed 500 characters")
    String posterUrl
){}
package cinema.app.demo.movies.domain.model;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class Movie {

    
    private final UUID id;
    private String title;
    private String description;
    private int durationMinutes;
    private String genre;
    private AgeRating ageRating;
    private String trailerUrl;
    private String posterUrl;
    private boolean active;
    private final Instant createdAt;    
    private Instant updatedAt;



    //Private constructor
    private Movie(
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
        this.id = Objects.requireNonNull(id, "Incorrect movie ID");
        this.createdAt = Objects.requireNonNull(createdAt, "Icorrect movie date");
        this.updatedAt = Objects.requireNonNull(updatedAt, "Icorrect movie updated date");

        setDetails(title, description, durationMinutes, genre, ageRating, trailerUrl, posterUrl, active);
    }





    public static Movie create(
        String title,
        String description,
        int durationMinutes,
        String genre,
        AgeRating ageRating,
        String trailerUrl,
        String posterUrl
    )
    {
        Instant now = Instant.now();
        return new Movie(
            UUID.randomUUID(),
            title,
            description,
            durationMinutes,
            genre,
            ageRating,
            trailerUrl,
            posterUrl,
            true, 
            now,
            now
        );
    }


    //Change movie db record to entity
    public static Movie reconstitute(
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
        return new Movie(
            id, title, description, durationMinutes, 
            genre, ageRating, trailerUrl, posterUrl, 
            active, createdAt, updatedAt
        );
    }




    //Update movie data
    public void updateDetails(
        String title,
        String description,
        int durationMinutes,
        String genre,
        AgeRating ageRating,
        String trailerUrl,
        String posterUrl,
        boolean active
    )
    {
        setDetails(title, description, durationMinutes, genre, ageRating, trailerUrl, posterUrl, active);
        this.updatedAt = Instant.now();
    }



    private void setDetails(
        String title, 
        String description, 
        int durationMinutes, 
        String genre, 
        AgeRating ageRating, 
        String trailerUrl,
        String posterUrl,
        boolean active
    )
    {
        if(title == null || title.isBlank() || title.length() > 200)
        {
            throw new IllegalArgumentException("Incorrect movie title");
        }

        if(genre == null || genre.isBlank() || genre.length() > 100){
            throw new IllegalArgumentException("Incorrect movie genre");
        }

        if(description.length() > 5000)
        {
            throw new IllegalArgumentException("Incorrect movie description");
        }

        if(durationMinutes <= 0 || durationMinutes > 600)
        {
            throw new IllegalArgumentException("Movie duration must be between 1 and 600 minutes");
        }

        if (ageRating == null) {
            throw new IllegalArgumentException("Age rating is required");
        }

        this.title = title.trim();
        this.description = description.trim();
        this.durationMinutes = durationMinutes;
        this.genre = genre.trim();
        this.ageRating = ageRating;
        this.trailerUrl = trailerUrl;
        this.posterUrl = posterUrl;
        this.active = active;
    }





    //Getters
    public UUID getUuid() {return id;}
    public String getTitle() {return title;}
    public String getDescription() { return description; }
    public int getDurationMinutes() { return durationMinutes; }
    public String getGenre() { return genre; }
    public AgeRating getAgeRating() { return ageRating; }
    public String getTrailerUrl() { return trailerUrl; }
    public String getPosterUrl() { return posterUrl; }
    public boolean isActive() { return active; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}

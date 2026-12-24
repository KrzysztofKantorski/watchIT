package cinema.app.demo.movies.infrastructure.presistence;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import cinema.app.demo.movies.domain.model.AgeRating;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;


@Entity
@Table(name="movies")
public class MovieJpaEntity {
    
    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "title", nullable = false, length = 200)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "duration_minutes", nullable = false)
    private int durationMinutes;

    @Enumerated(EnumType.STRING)
    @Column(name = "age_rating", nullable = false, length = 20)
    private AgeRating ageRating;

    @Column(name = "trailer_url", length = 500)
    private String trailerUrl;

    @Column(name = "poster_url", length = 500)
    private String posterUrl;

    @Column(name = "active", nullable = false)
    private boolean active;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    //Many-to-many relation with genres
    @ManyToMany(fetch = FetchType.EAGER) 
    @JoinTable(
        name = "movie_genres",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    private Set<GenreJpaEntity> genres = new HashSet<>();


    //Required by JPA
    protected MovieJpaEntity() 
    {

    }



    public MovieJpaEntity(
        UUID id, String title, Set<GenreJpaEntity> genres, String description, int durationMinutes,
        AgeRating ageRating, String trailerUrl,
        String posterUrl, boolean active, Instant createdAt, Instant updatedAt
    ) 
    {
        this.id = id;
        this.title = title;
        this.genres = genres != null ? genres : new HashSet<>();
        this.description = description;
        this.durationMinutes = durationMinutes;
        this.ageRating = ageRating;
        this.trailerUrl = trailerUrl;
        this.posterUrl = posterUrl;
        this.active = active;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }



    //Getters
    public UUID getId() { return id; }
    public String getTitle() { return title; }
    public Set<GenreJpaEntity> getGenres() { return genres; }
    public String getDescription() { return description; }
    public int getDurationMinutes() { return durationMinutes; }
    public AgeRating getAgeRating() { return ageRating; }
    public String getTrailerUrl() { return trailerUrl; }
    public String getPosterUrl() { return posterUrl; }
    public boolean isActive() { return active; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }

}

package cinema.app.demo.movies.infrastructure.presistence;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SpringDataGenreRepository extends JpaRepository<GenreJpaEntity, UUID>{

    @Query(value = 
        """
            SELECT g.* FROM genres g 
            INNER JOIN movie_genres mg ON g.id == mg.genre_id
            WHERE mg.movie_id = :movieId
        """, 
        nativeQuery = true)

    List<GenreJpaEntity> findAllByMovieId(@Param("movieId") UUID movieId);
}

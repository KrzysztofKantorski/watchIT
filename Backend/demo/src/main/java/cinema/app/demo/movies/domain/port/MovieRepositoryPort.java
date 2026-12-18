package cinema.app.demo.movies.domain.port;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import cinema.app.demo.movies.domain.model.Movie;

public interface MovieRepositoryPort {
    Movie save(Movie movie);
    Optional<Movie> findById(UUID id);
    List<Movie> findAllActive();
    List<Movie> findAll();
    boolean existsById(UUID id);
    void deleteById(UUID id);
}

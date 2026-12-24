package cinema.app.demo.movies.domain.port;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import cinema.app.demo.movies.domain.model.Genre;


public interface GenreRepositoryPort {
    Genre save(Genre genre);
    Optional<Genre> findById(UUID id);
    List<Genre> findAll();
    List<Genre> findByMovieId(UUID id);
    List<Genre> findAllByIds(Set<UUID> ids);
    void deleteById(UUID id);
}

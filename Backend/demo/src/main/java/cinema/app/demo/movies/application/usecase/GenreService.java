package cinema.app.demo.movies.application.usecase;

import java.util.List;
import java.util.UUID;

import cinema.app.demo.movies.domain.model.Genre;
import cinema.app.demo.movies.domain.port.GenreRepositoryPort;

public class GenreService {
     private final GenreRepositoryPort genreRepository;

    public GenreService(GenreRepositoryPort genreRepository) {
        this.genreRepository = genreRepository;
    }

    public List<Genre> getAll() {
        return genreRepository.findAll();
    }

    public Genre getById(UUID id) {
        return genreRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Genre not found: " + id));
    }

    public Genre create(String name) {
        Genre genre = Genre.create(name);
        return genreRepository.save(genre);
    }

    public Genre update(UUID id, String name) {
        Genre existing = getById(id);
        existing.updateName(name);
        return genreRepository.save(existing);
    }

    public void delete(UUID id) {
        genreRepository.deleteById(id);
    }
}

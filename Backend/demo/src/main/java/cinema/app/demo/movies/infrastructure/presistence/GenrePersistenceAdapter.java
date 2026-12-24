package cinema.app.demo.movies.infrastructure.presistence;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import cinema.app.demo.movies.domain.model.Genre;
import cinema.app.demo.movies.domain.port.GenreRepositoryPort;
import org.springframework.transaction.annotation.Transactional;



@Repository
@Transactional(readOnly = true)
public class GenrePersistenceAdapter implements GenreRepositoryPort{

    private final SpringDataGenreRepository jpaRepository;

    public GenrePersistenceAdapter(SpringDataGenreRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }


    
    @Override
    @Transactional
    public Genre save(Genre genre) {
        GenreJpaEntity saved = jpaRepository.save(toEntity(genre));
        return toDomain(saved);
    }


    @Override
    public Optional<Genre> findById(UUID id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }


    @Override
    public List<Genre> findAll() {
        return jpaRepository.findAll().stream()
            .map(this::toDomain)
            .toList();
    }


    @Override
    public List<Genre> findByMovieId(UUID id) {
        return jpaRepository.findAllByMovieId(id).stream()
            .map(this::toDomain)
            .toList();
    }


    @Override
    public List<Genre> findAllByIds(Set<UUID> ids) {


        return jpaRepository.findAllById(ids).stream()
            .map(this::toDomain)
            .toList();
    }


    @Override
    @Transactional
    public void deleteById(UUID id) {
        jpaRepository.deleteById(id);
    }
    
    private GenreJpaEntity toEntity(Genre genre) {
        return new GenreJpaEntity(genre.getId(), genre.getName());
    }
    

    private Genre toDomain(GenreJpaEntity entity)
    {
        return Genre.reconstitute(entity.getId(), entity.getName());
    }



    
}

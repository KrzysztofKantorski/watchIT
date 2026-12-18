package cinema.app.demo.movies.infrastructure.presistence;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Repository;
import cinema.app.demo.movies.domain.model.Movie;
import cinema.app.demo.movies.domain.port.MovieRepositoryPort;
import org.springframework.transaction.annotation.Transactional;



@Repository
@Transactional(readOnly = true)
public class MoviePersistenceAdapter implements MovieRepositoryPort{
    
    private final SpringDataMovieRepository jpaRepository;

    public MoviePersistenceAdapter(SpringDataMovieRepository jpaRepository) 
    {
        this.jpaRepository = jpaRepository;
    }



    @Override
    @Transactional
    public Movie save(Movie movie){
        MovieJpaEntity entity = toEntity(movie);
        MovieJpaEntity saved = jpaRepository.save(entity);

        return toDomain(saved);
    }

    
    @Override
    public Optional<Movie> findById(UUID id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }


    @Override
    public List<Movie> findAllActive() {
        return jpaRepository.findAllByActiveTrueOrderByCreatedAtDesc().stream()
            .map(this::toDomain)
            .toList();
    }


    @Override
    public List<Movie> findAll() {
        return jpaRepository.findAll().stream()
            .map(this::toDomain)
            .toList();
    }



    @Override
    public boolean existsById(UUID id) {
        return jpaRepository.existsById(id);
    }
    

    @Override
    @Transactional
    public void deleteById(UUID id) {
        jpaRepository.deleteById(id);
    }




    //domain entity -> JPA model
    private MovieJpaEntity toEntity(Movie movie){
        return new MovieJpaEntity(
            movie.getUuid(),
            movie.getTitle(),
            movie.getDescription(),
            movie.getDurationMinutes(),
            movie.getGenre(),
            movie.getAgeRating(),
            movie.getTrailerUrl(),
            movie.getPosterUrl(),
            movie.isActive(),
            movie.getCreatedAt(),
            movie.getUpdatedAt()
        );
    }



    //JPA Entity -> Domain
    private Movie toDomain(MovieJpaEntity entity) {
        return Movie.reconstitute(
            entity.getId(),
            entity.getTitle(),
            entity.getDescription(),
            entity.getDurationMinutes(),
            entity.getGenre(),
            entity.getAgeRating(),
            entity.getTrailerUrl(),
            entity.getPosterUrl(),
            entity.isActive(),
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }
}

package cinema.app.demo.movies.application.usecase;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import cinema.app.demo.movies.application.command.UpdateMovieCommand;
import cinema.app.demo.movies.domain.exception.MovieNotFoundException;
import cinema.app.demo.movies.domain.model.Genre;
import cinema.app.demo.movies.domain.model.Movie;
import cinema.app.demo.movies.domain.port.GenreRepositoryPort;
import cinema.app.demo.movies.domain.port.MovieRepositoryPort;



public class UpdateMovieUseCase {
    private final MovieRepositoryPort movieRepository;
    private final GenreRepositoryPort genreRepository;

    public UpdateMovieUseCase(MovieRepositoryPort movieRepository, GenreRepositoryPort genreRepository){
        this.movieRepository = movieRepository;
        this.genreRepository = genreRepository;
    }

    public Movie execute(UpdateMovieCommand command){

        Movie existingMovie = movieRepository.findById(command.id())
            .orElseThrow(
                () -> new MovieNotFoundException(command.id())
            );
        
        Set<Genre> genres = resolveGenres(command.genreIds());
        
        existingMovie.updateDetails(
            command.title(),
            genres,
            command.description(),
            command.durationMinutes(),
            command.ageRating(),
            command.trailerUrl(),
            command.posterUrl(),
            command.active()
        );


        return movieRepository.save(existingMovie);

    }


    private Set<Genre> resolveGenres(Set<UUID> genreIds)
    {

        if(genreIds == null || genreIds.isEmpty())
        {
            return Set.of();
        }

        List<Genre> found = genreRepository.findAllByIds(genreIds);

        if(found.size() != genreIds.size())
        {
            throw new IllegalArgumentException("One or more genres do not exist");
        }    


        return new HashSet<>(found);
    }
}

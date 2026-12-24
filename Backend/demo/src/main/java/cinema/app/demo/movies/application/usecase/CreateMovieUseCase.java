package cinema.app.demo.movies.application.usecase;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import cinema.app.demo.movies.application.command.CreateMovieCommand;
import cinema.app.demo.movies.domain.model.Genre;
import cinema.app.demo.movies.domain.model.Movie;
import cinema.app.demo.movies.domain.port.GenreRepositoryPort;
import cinema.app.demo.movies.domain.port.MovieRepositoryPort;



public class CreateMovieUseCase {
    
    private final MovieRepositoryPort movieRepository;
    private final GenreRepositoryPort genreRepository;

    public CreateMovieUseCase(MovieRepositoryPort movieRepository, GenreRepositoryPort genreRepository)
    {
        this.movieRepository = movieRepository;
        this.genreRepository = genreRepository;
    }

    public Movie execute(CreateMovieCommand command)
    {
        Set<Genre> genres = resolveGenres(command.genreIds());
        Movie movie = Movie.create(
            command.title(),
            genres,
            command.description(),
            command.durationMinutes(),
            command.ageRating(),
            command.trailerUrl(),
            command.posterUrl()
        );

        return movieRepository.save(movie);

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

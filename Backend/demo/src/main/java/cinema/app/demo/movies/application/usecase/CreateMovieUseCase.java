package cinema.app.demo.movies.application.usecase;

import cinema.app.demo.movies.application.command.CreateMovieCommand;
import cinema.app.demo.movies.domain.model.Movie;
import cinema.app.demo.movies.domain.port.MovieRepositoryPort;



public class CreateMovieUseCase {
    
    private final MovieRepositoryPort movieRepository;

    public CreateMovieUseCase(MovieRepositoryPort movieRepository)
    {
        this.movieRepository = movieRepository;
    }

    public Movie execute(CreateMovieCommand command)
    {
        Movie movie = Movie.create(
            command.title(),
            command.description(),
            command.durationMinutes(),
            command.genre(),
            command.ageRating(),
            command.trailerUrl(),
            command.posterUrl()
        );

        return movieRepository.save(movie);

    }
}

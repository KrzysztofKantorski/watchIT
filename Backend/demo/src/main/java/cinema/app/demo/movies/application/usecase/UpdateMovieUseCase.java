package cinema.app.demo.movies.application.usecase;

import cinema.app.demo.movies.application.command.UpdateMovieCommand;
import cinema.app.demo.movies.domain.exception.MovieNotFoundException;
import cinema.app.demo.movies.domain.model.Movie;
import cinema.app.demo.movies.domain.port.MovieRepositoryPort;



public class UpdateMovieUseCase {
    private final MovieRepositoryPort movieRepository;

    public UpdateMovieUseCase(MovieRepositoryPort movieRepository){
        this.movieRepository = movieRepository;
    }

    public Movie execute(UpdateMovieCommand command){

        Movie existingMovie = movieRepository.findById(command.id())
            .orElseThrow(
                () -> new MovieNotFoundException(command.id())
            );
        
        existingMovie.updateDetails(
            command.title(),
            command.description(),
            command.durationMinutes(),
            command.genre(),
            command.ageRating(),
            command.trailerUrl(),
            command.posterUrl(),
            command.active()
        );


        return movieRepository.save(existingMovie);

    }
}

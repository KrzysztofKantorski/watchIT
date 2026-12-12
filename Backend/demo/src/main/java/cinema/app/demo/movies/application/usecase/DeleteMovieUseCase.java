package cinema.app.demo.movies.application.usecase;

import java.util.UUID;

import cinema.app.demo.movies.domain.exception.MovieNotFoundException;
import cinema.app.demo.movies.domain.port.MovieRepositoryPort;



public class DeleteMovieUseCase {

    private final MovieRepositoryPort movieRepository;

    public DeleteMovieUseCase(MovieRepositoryPort movieRepository) {
        this.movieRepository = movieRepository;
    }



    public void execute(UUID id){
        
        if(!movieRepository.existsById(id))
        {
            throw new MovieNotFoundException(id);
        }

        movieRepository.deleteById(id);
    }
}

package cinema.app.demo.movies.application.usecase;

import java.util.List;
import java.util.UUID;

import cinema.app.demo.movies.domain.exception.MovieNotFoundException;
import cinema.app.demo.movies.domain.model.Movie;
import cinema.app.demo.movies.domain.port.MovieRepositoryPort;



public class GetMovieUseCase {


    private final MovieRepositoryPort movieRepository;

    public GetMovieUseCase(MovieRepositoryPort movieRepository){
        this.movieRepository = movieRepository;
    }

    

    public Movie getById(UUID id){
        return movieRepository.findById(id)
            .orElseThrow(()-> new MovieNotFoundException(id));
    }

    public List<Movie> getAllActive(){
        return movieRepository.findAllActive();
    }

    public List<Movie> getAllForAdmin() {
        return movieRepository.findAll();
    }
}

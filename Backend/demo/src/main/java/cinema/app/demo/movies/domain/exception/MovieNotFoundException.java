package cinema.app.demo.movies.domain.exception;

import java.util.UUID;

public class MovieNotFoundException extends RuntimeException {
    public MovieNotFoundException(UUID id){
        super("Movie not found with ID: " + id);
    }
}

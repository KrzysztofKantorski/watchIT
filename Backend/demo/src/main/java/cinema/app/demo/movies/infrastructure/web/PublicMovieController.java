package cinema.app.demo.movies.infrastructure.web;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cinema.app.demo.movies.application.usecase.GetMovieUseCase;
import cinema.app.demo.movies.infrastructure.web.dto.Response.MovieResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;




@RestController
@RequestMapping("/api/v1/movies")

//Swagger identifier
@Tag(name = "Movies (Public)", description = "Public movies list")

public class PublicMovieController {
    private final GetMovieUseCase movieUseCase;

    public PublicMovieController(GetMovieUseCase movieUseCase)
    {
        this.movieUseCase = movieUseCase;
    }


    //Get all movies
    @GetMapping
    @Operation(summary = "Get all available movies")
    public ResponseEntity<List<MovieResponse>> GetAllMovies(){

        List<MovieResponse> movies = movieUseCase.getAllActive().stream()
            .map(MovieResponse::fromDomain)
            .toList();
        
        return ResponseEntity.ok(movies);
    }


    //Get movie by id
    @GetMapping("/{movieId}")
    @Operation(summary = "Get movie by id")
    public ResponseEntity<MovieResponse> getMovieById(@PathVariable UUID movieId) {
        MovieResponse response = MovieResponse.fromDomain(movieUseCase.getById(movieId));

        return ResponseEntity.ok(response);

    }
    


}

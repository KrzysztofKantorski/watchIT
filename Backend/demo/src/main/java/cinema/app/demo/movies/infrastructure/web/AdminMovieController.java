package cinema.app.demo.movies.infrastructure.web;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import cinema.app.demo.movies.application.command.CreateMovieCommand;
import cinema.app.demo.movies.application.command.UpdateMovieCommand;
import cinema.app.demo.movies.application.usecase.CreateMovieUseCase;
import cinema.app.demo.movies.application.usecase.DeleteMovieUseCase;
import cinema.app.demo.movies.application.usecase.GetMovieUseCase;
import cinema.app.demo.movies.application.usecase.UpdateMovieUseCase;
import cinema.app.demo.movies.domain.model.Movie;
import cinema.app.demo.movies.infrastructure.web.dto.Request.CreateMovieRequest;
import cinema.app.demo.movies.infrastructure.web.dto.Request.UpdateMovieRequest;
import cinema.app.demo.movies.infrastructure.web.dto.Response.MovieResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;



@RestController
@RequestMapping("/api/v1/admin/movies")
@Tag(name = "Movies (Admin)", description = "Movies management")

public class AdminMovieController {

    //Use cases
    private final CreateMovieUseCase createMovieUseCase;
    private final UpdateMovieUseCase updateMovieUseCase;
    private final DeleteMovieUseCase deleteMovieUseCase;
    private final GetMovieUseCase getMovieUseCase;


    public AdminMovieController(
        CreateMovieUseCase createMovieUseCase, 
        UpdateMovieUseCase updateMovieUseCase, 
        DeleteMovieUseCase deleteMovieUseCase, 
        GetMovieUseCase getMovieUseCase
    )
    {
        this.createMovieUseCase = createMovieUseCase;
        this.updateMovieUseCase = updateMovieUseCase;
        this.deleteMovieUseCase = deleteMovieUseCase;
        this.getMovieUseCase = getMovieUseCase;
    }



    //Get movies
    @GetMapping
    @Operation(summary = "Get all movies (also inactive)")
    public ResponseEntity<List<MovieResponse>> getAllMovies(){

        List<MovieResponse> movies = getMovieUseCase.getAllForAdmin().stream()
            .map(MovieResponse::fromDomain)
            .toList();

        return ResponseEntity.ok(movies);

    }


    //Add movie
    @PostMapping
    @Operation(summary = "Add new movie")
    public ResponseEntity<MovieResponse> createMovie( @Valid @RequestBody CreateMovieRequest request)
    {
        CreateMovieCommand command = new CreateMovieCommand(
            request.title(),
            request.genreIds(),
            request.description(),
            request.durationMinutes(),
            request.ageRating(),
            request.trailerUrl(),
            request.posterUrl()
        );

        Movie created = createMovieUseCase.execute(command);


        URI location = ServletUriComponentsBuilder
            .fromPath("/api/v1/movies/{id}")
            .buildAndExpand(created.getUuid())
            .toUri();


        return ResponseEntity.created(location).body(MovieResponse.fromDomain(created));
    }




    //Update movie
    @PutMapping("/{movieId}")
    @Operation(summary = "Update movie data")
    public ResponseEntity<MovieResponse> updateMovie(
        @PathVariable UUID movieId,
        @Valid @RequestBody UpdateMovieRequest request
    )
    {
        UpdateMovieCommand command = new UpdateMovieCommand(
            movieId,
            request.title(),
            request.genreIds(),
            request.description(),
            request.durationMinutes(),
            request.ageRating(),
            request.trailerUrl(),
            request.posterUrl(),
            request.active()
        );

        Movie updated = updateMovieUseCase.execute(command);

        return ResponseEntity.ok(MovieResponse.fromDomain(updated));
    }


    
    //Delete movie
    @DeleteMapping("/{movieId}")
    @Operation(summary = "Delete movie")
    public ResponseEntity<Void> deleteMovie(
        @PathVariable UUID movieId
    )
    {
        deleteMovieUseCase.execute(movieId);

        return ResponseEntity.noContent().build();
    }


}

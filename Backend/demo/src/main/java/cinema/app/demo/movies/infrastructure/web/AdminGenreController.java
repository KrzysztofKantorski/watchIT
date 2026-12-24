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

import cinema.app.demo.movies.application.usecase.GenreService;
import cinema.app.demo.movies.domain.model.Genre;
import cinema.app.demo.movies.infrastructure.web.dto.Request.GenreRequest;
import cinema.app.demo.movies.infrastructure.web.dto.Response.GenreResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;



@RestController
@RequestMapping("/api/v1/admin/genres")
@Tag(name = "Genres (Admin)", description = "Genre management")
public class AdminGenreController {



    private final GenreService genreService;

    public AdminGenreController(GenreService genreService) {
        this.genreService = genreService;
    }



    @GetMapping
    @Operation(summary = "Get all genres")
    public ResponseEntity<List<GenreResponse>> getAll(){

        List<GenreResponse> genres = genreService.getAll().stream()
            .map(GenreResponse::fromDomain)
            .toList();

        return ResponseEntity.ok(genres);
    }



    @PostMapping
    @Operation(summary = "Add new genre")
    public ResponseEntity<GenreResponse> create(@Valid @RequestBody GenreRequest request)
    {
        Genre created = genreService.create(request.name());

        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(created.getId())
            .toUri();


        return ResponseEntity.created(location).body(GenreResponse.fromDomain(created));
    }

    @PutMapping("/{genreId}")
    @Operation(summary = "Update genre name")
    public ResponseEntity<GenreResponse> update(
        @PathVariable UUID genreId,
        @Valid @RequestBody GenreRequest request
    ) {
        Genre updated = genreService.update(genreId, request.name());
        return ResponseEntity.ok(GenreResponse.fromDomain(updated));
    }



    @DeleteMapping("/{genreId}")
    @Operation(summary = "Delete genre")
    public ResponseEntity<Void> delete(@PathVariable UUID genreId) {
        genreService.delete(genreId);
        return ResponseEntity.noContent().build();
    }

}

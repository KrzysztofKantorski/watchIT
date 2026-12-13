package cinema.app.demo.movies.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import cinema.app.demo.movies.application.usecase.CreateMovieUseCase;
import cinema.app.demo.movies.application.usecase.DeleteMovieUseCase;
import cinema.app.demo.movies.application.usecase.GetMovieUseCase;
import cinema.app.demo.movies.application.usecase.UpdateMovieUseCase;
import cinema.app.demo.movies.domain.port.MovieRepositoryPort;


//Inject MovieRepositoryPort


@Configuration
public class MovieModuleConfig {

    @Bean
    public CreateMovieUseCase createMovieUseCase(MovieRepositoryPort movieRepositoryPort) {
        return new CreateMovieUseCase(movieRepositoryPort);
    }

    @Bean
    public UpdateMovieUseCase updateMovieUseCase(MovieRepositoryPort movieRepositoryPort) {
        return new UpdateMovieUseCase(movieRepositoryPort);
    }

    @Bean
    public DeleteMovieUseCase deleteMovieUseCase(MovieRepositoryPort movieRepositoryPort) {
        return new DeleteMovieUseCase(movieRepositoryPort);
    }

    @Bean
    public GetMovieUseCase getMovieUseCase(MovieRepositoryPort movieRepositoryPort) {
        return new GetMovieUseCase(movieRepositoryPort);
    }
}

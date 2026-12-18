package cinema.app.demo.movies.infrastructure.presistence;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataMovieRepository extends JpaRepository<MovieJpaEntity, UUID>{
    List<MovieJpaEntity> findAllByActiveTrueOrderByCreatedAtDesc();
}

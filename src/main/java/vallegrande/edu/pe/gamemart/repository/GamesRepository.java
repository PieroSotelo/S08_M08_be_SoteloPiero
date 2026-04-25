package vallegrande.edu.pe.gamemart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vallegrande.edu.pe.gamemart.model.Games;

public interface GamesRepository extends JpaRepository<Games, Integer> {
}

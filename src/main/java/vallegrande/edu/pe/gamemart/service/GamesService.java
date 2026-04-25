package vallegrande.edu.pe.gamemart.service;

import org.springframework.stereotype.Service;
import vallegrande.edu.pe.gamemart.model.Games;
import vallegrande.edu.pe.gamemart.repository.GamesRepository;

import java.util.List;

@Service
public class GamesService {

	private final GamesRepository repository;

	public GamesService(GamesRepository repository) {
		this.repository = repository;
	}

	public List<Games> getAll() {
		return repository.findAll();
	}

	public Games save(Games games) {
		return repository.save(games);
	}

	public void delete(Integer id) {
		repository.deleteById(id);
	}
}

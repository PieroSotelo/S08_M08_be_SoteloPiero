package vallegrande.edu.pe.gamemart.controller;

import org.springframework.web.bind.annotation.*;
import vallegrande.edu.pe.gamemart.model.Games;
import vallegrande.edu.pe.gamemart.service.GamesService;

import java.util.List;

@RestController
@RequestMapping("/games")
@CrossOrigin("*")
public class GamesController {

    private final GamesService service;

    public GamesController(GamesService service) {
        this.service = service;
    }

    @GetMapping
    public List<Games> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Games create(@RequestBody Games games){
        games.setId(null);
        return service.save(games);
    }

    @PutMapping("/{id}")
    public Games update(@PathVariable Integer id, @RequestBody Games games){
        games.setId(id);
        return service.save(games);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){
        service.delete(id);
    }
}


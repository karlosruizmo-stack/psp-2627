package com.pokemon_backend;

import com.pokemon_backend.infraestructura.PokemonRepository;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/pokemons")
public class PokemonController {
    private final PokemonRepository repository;

    public PokemonController(PokemonRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public void createPokemon(@RequestBody Pokemon p) throws SQLException {
        repository.createPokemon(p);
    }

    @GetMapping("/{id}")
    public Pokemon getPokemonById(@PathVariable int id) throws SQLException {
        return repository.getPokemonById(id);
    }

    @GetMapping
    public List<Pokemon> getPokemons() throws SQLException {
        return repository.getPokemons();
    }

    @PutMapping("/{id}")
    public void updatePokemon(@PathVariable int id, @RequestBody Pokemon p) throws SQLException {
        p.setId(id);
        repository.updatePokemon(p);
    }

    @DeleteMapping("/{id}")
    public void deletePokemon(@PathVariable int id) throws SQLException {
        repository.deletePokemon(id);
    }
}
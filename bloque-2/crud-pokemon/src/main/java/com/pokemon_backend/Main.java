package com.pokemon_backend;

import com.pokemon_backend.infraestructura.PokemonRepository;

public class Main {
    public static void main(String[] args) throws Exception {
        PokemonController controller = new PokemonController(new PokemonRepository());

        Pokemon p1 = new Pokemon(1, "bulbasaur", "grass", 64, 1, 69);
        Pokemon p2 = new Pokemon(2, "charmander", "fire", 62, 5, 85);

        controller.createPokemon(p1);


        System.out.println("Pokemon 1 igual: " + p1.equals(controller.getPokemonById(1)));
        System.out.println("Pokemon 2 igual: " + p2.equals(controller.getPokemonById(2)));

        p1.setName("ivysaur");
        controller.updatePokemon(1, p1);
        System.out.println("Actualizado: " + controller.getPokemonById(1));

        controller.deletePokemon(2);

        System.out.println("Todos:");
        controller.getPokemons().forEach(System.out::println);
    }
}
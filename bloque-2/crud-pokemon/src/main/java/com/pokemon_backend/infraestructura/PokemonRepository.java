package com.pokemon_backend.infraestructura;

import com.pokemon_backend.Pokemon;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PokemonRepository {
    private final Connection conn;

    public PokemonRepository() throws SQLException {
        conn = DriverManager.getConnection("jdbc:sqlite::memory:");
        conn.createStatement().execute("CREATE TABLE pokemon ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "name TEXT, type TEXT, base_experience INTEGER, "
                + "pokemon_order INTEGER, weight INTEGER)");
    }

    public void createPokemon(Pokemon p) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO pokemon (name, type, base_experience, pokemon_order, weight) VALUES (?, ?, ?, ?, ?)");
        ps.setString(1, p.getName());
        ps.setString(2, p.getType());
        ps.setInt(3, p.getBaseExperience());
        ps.setInt(4, p.getOrder());
        ps.setInt(5, p.getWeight());
        ps.executeUpdate();
    }

    public void updatePokemon(Pokemon p) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(
                "UPDATE pokemon SET name=?, type=?, base_experience=?, pokemon_order=?, weight=? WHERE id=?");
        ps.setString(1, p.getName());
        ps.setString(2, p.getType());
        ps.setInt(3, p.getBaseExperience());
        ps.setInt(4, p.getOrder());
        ps.setInt(5, p.getWeight());
        ps.setInt(6, p.getId());
        ps.executeUpdate();
    }

    public Pokemon getPokemonById(int id) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM pokemon WHERE id=?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        return rs.next() ? map(rs) : null;
    }

    public List<Pokemon> getPokemons() throws SQLException {
        List<Pokemon> lista = new ArrayList<>();
        ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM pokemon");
        while (rs.next()) {
            lista.add(map(rs));
        }
        return lista;
    }

    public void deletePokemon(int id) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("DELETE FROM pokemon WHERE id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
    }

    private Pokemon map(ResultSet rs) throws SQLException {
        return new Pokemon(rs.getInt("id"), rs.getString("name"), rs.getString("type"),
                rs.getInt("base_experience"), rs.getInt("pokemon_order"), rs.getInt("weight"));
    }
}
package com.pokemon_backend.infraestructura;

import com.pokemon_backend.domain.Pokemon;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PokemonRepository {
    private final Connection conn;

    public PokemonRepository() throws SQLException {
        conn = DriverManager.getConnection("jdbc:sqlite::memory:");
        conn.createStatement().execute("CREATE TABLE pokemon ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "name TEXT, type TEXT, base_experience INTEGER, "
                + "pokemon_order INTEGER, weight INTEGER)");
    }
}
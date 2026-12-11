package src.dao;

import src.model.PokeEx;
import src.model.Pokemon;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PokemonDAO
{
    public void adicionarPokemon(Pokemon pokemon) throws SQLException
    {
        String sql = "INSERT INTO Pokemon (nome_pokemon, tipo1, tipo2, hp, ataque, defesa, ataque_especial, defesa_especial, velocidade) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try(Connection conn = ConnectionFactory.getConnection(); 
        PreparedStatement stmt = conn.prepareStatement(sql))
        {
            stmt.setString(1, pokemon.getNome());
            stmt.setString(2, pokemon.getTipo1());
            stmt.setString(3, pokemon.getTipo2());
            stmt.setInt(4, pokemon.getHp());
            stmt.setInt(5, pokemon.getAttack());
            stmt.setInt(6, pokemon.getDefense());
            stmt.setInt(7, pokemon.getSpecial_attack());
            stmt.setInt(8, pokemon.getSpecial_defense());
            stmt.setInt(9, pokemon.getSpeed());
            stmt.executeUpdate();
        }
    }

    public boolean removerPokemon(Pokemon pokemon) throws SQLException
    {
        String sql = "DELETE FROM Pokemon WHERE nome_pokemon = ?";

        try (Connection conn = ConnectionFactory.getConnection(); 
        PreparedStatement stmt = conn.prepareStatement(sql)) 
        {
            stmt.setString(1, pokemon.getNome());
            return stmt.executeUpdate() > 0;
        }
    }

    static public List<Pokemon> listarPokemon() throws SQLException, PokeEx
    {
        List<Pokemon> pokemons = new ArrayList<>();
        String sql = "SELECT nome_pokemon, tipo1, tipo2, hp, ataque, defesa, ataque_especial, defesa_especial, velocidade FROM Pokemon ORDER BY nome_pokemon";

        try (Connection conn = ConnectionFactory.getConnection(); 
        PreparedStatement stmt = conn.prepareStatement(sql); 
        ResultSet rs = stmt.executeQuery())
        {
            while (rs.next()) 
            {
                Pokemon pokemon = new Pokemon
                (
                    rs.getString("nome_pokemon"),
                    rs.getString("tipo1"),
                    rs.getString("tipo2"),
                    rs.getInt("hp"),
                    rs.getInt("ataque"),
                    rs.getInt("defesa"),
                    rs.getInt("ataque_especial"),
                    rs.getInt("defesa_especial"),
                    rs.getInt("velocidade")
                );
                pokemons.add(pokemon);
            }
        }
        return pokemons;
    }
}
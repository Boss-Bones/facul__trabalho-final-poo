package src.dao;

import src.model.PokeEx;
import src.model.Movimento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MovimentoDAO
{
    public void adicionarMovimento(Movimento movimento) throws SQLException
    {
        String sql = "INSERT INTO Movimento (nome_movimento, tipo_movimento, poder, precisao, descricao) VALUES (?, ?, ?, ?, ?)";
        try(Connection conn = ConnectionFactory.getConnection(); 
        PreparedStatement stmt = conn.prepareStatement(sql))
        {
            stmt.setString(1, movimento.getNome());
            stmt.setString(2, movimento.getTipo());
            stmt.setInt(3, movimento.getPoder());
            stmt.setInt(4, movimento.getPrecisao());
            stmt.setString(5, movimento.getDescricao());
            stmt.executeUpdate();
        }
    }

    public boolean removerMovimento(Movimento movimento) throws SQLException
    {
        String sql = "DELETE FROM Movimento WHERE nome_movimento = ?";

        try (Connection conn = ConnectionFactory.getConnection(); 
        PreparedStatement stmt = conn.prepareStatement(sql)) 
        {
            stmt.setString(1, movimento.getNome());
            return stmt.executeUpdate() > 0;
        }
    }

    static public List<Movimento> listarMovimento() throws SQLException, PokeEx
    {
        List<Movimento> movimentos = new ArrayList<>();
        String sql = "SELECT nome_movimento, tipo, poder, precisao, descricao FROM Movimento ORDER BY nome_movimento";

        try (Connection conn = ConnectionFactory.getConnection(); 
        PreparedStatement stmt = conn.prepareStatement(sql); 
        ResultSet rs = stmt.executeQuery())
        {
            while (rs.next()) 
            {
                Movimento movimento = new Movimento
                (
                    rs.getString("nome_movimento"),
                    rs.getString("tipo"),
                    rs.getInt("poder"),
                    rs.getInt("precisao"),
                    rs.getString("descricao")
                );
                movimentos.add(movimento);
            }
        }
        return movimentos;
    }
}
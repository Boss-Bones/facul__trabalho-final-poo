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
        try(Connection conn = ConnectionFactory.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {
            stmt.setString(1, movimento.getNome());
            stmt.setString(2, movimento.getTipo());
            stmt.setInt(3, movimento.getPoder());
        }
    }

    public void removerMovimento()

    public void listarMovimento()
}
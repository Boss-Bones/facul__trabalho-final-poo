package src.dao;

import src.model.Geracao;
import src.model.Jogo;
import src.model.PokeEx;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GeracaoDAO 
{
    
    public void inserirGeracao()
    {
        
    }
    
    public void removerGeracao(){}
    
    public void listarTodos(){} // vai listar todos os jogos e suas respectivas gerações
    // o jogo pode estar em uma geração

    public void inserirJogo(Jogo jogo) throws SQLException
    {
        String sql = "INSERT INTO Jogo (nome_jogo, regiao, ano, id_gen) VALUES (?, ?, ?, ?)";
        try(Connection conn = ConnectionFactory.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {
            stmt.setString(1, jogo.getNome());
            stmt.setString(2, jogo.getRegiao());
            stmt.setInt(3, jogo.getAno());
        }
    }

    public boolean removerJogo(Geracao jogo) 
    {

        return true;
    }

    
}

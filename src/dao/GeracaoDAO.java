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
    
    public void inserirGeracao(Geracao geracao) throws SQLException
    {
        String sql = "INSERT INTO Geracao (id_gen, plataforma) VALUES (?, ?)";
        try(Connection conn = ConnectionFactory.getConnection(); 
        PreparedStatement stmt = conn.prepareStatement(sql))
        {
            stmt.setInt(1, geracao.getGeracao());
            stmt.setString(2, geracao.getPlataforma());
            stmt.executeUpdate();
        }
    }
    
    public boolean removerGeracao(Geracao geracao) throws SQLException
    {
        String sql = "DELETE FROM Geracao WHERE id_gen = ?";

        try (Connection conn = ConnectionFactory.getConnection(); 
        PreparedStatement stmt = conn.prepareStatement(sql)) 
        {
            stmt.setInt(1, geracao.getGeracao());
            return stmt.executeUpdate() > 0;
        }
    }
    
    static public List<Geracao> listarGeracao() throws SQLException, PokeEx
    {
        List<Geracao> geracoes = new ArrayList<>();
        String sql = "SELECT id_gen, plataforma FROM Geracao ORDER BY id_gen";

        try (Connection conn = ConnectionFactory.getConnection(); 
        PreparedStatement stmt = conn.prepareStatement(sql); 
        ResultSet rs = stmt.executeQuery())
        {
            while (rs.next()) 
            {
                Geracao geracao = new Geracao
                (
                    rs.getInt("id_gen"),
                    rs.getString("plataforma")
                );
                geracoes.add(geracao);
            }
        }
        return geracoes;
    }

    public void inserirJogo(Jogo jogo, Integer idGeracao) throws SQLException
    {
        String sql = "INSERT INTO Jogo (nome_jogo, regiao, ano, id_gen) VALUES (?, ?, ?, ?)";
        try(Connection conn = ConnectionFactory.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {
            stmt.setString(1, jogo.getNome());
            stmt.setString(2, jogo.getRegiao());
            stmt.setInt(3, jogo.getAno());
            stmt.setInt(4, idGeracao);
            stmt.executeUpdate();
        }
    }

    public boolean removerJogo(Jogo jogo) throws SQLException
    {
        String sql = "DELETE FROM Jogo WHERE nome_jogo = ?";

        try (Connection conn = ConnectionFactory.getConnection(); 
        PreparedStatement stmt = conn.prepareStatement(sql)) 
        {
            stmt.setString(1, jogo.getNome());
            return stmt.executeUpdate() > 0;
        }
    }

    public List<Jogo> listarJogos() throws SQLException, PokeEx 
    {
        List<Jogo> jogos = new ArrayList<>();
        String sql = """
            SELECT j.nome_jogo, j.regiao, j.ano, g.id_gen, g.plataforma
            FROM Jogo j
            INNER JOIN Geracao g ON j.id_gen = g.id_gen
            ORDER BY j.nome_jogo
        """;

        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) 
            {
                while (rs.next()) 
                {
                    Geracao gen = new Geracao(rs.getInt("id_gen"), rs.getString("plataforma"));
                    Jogo jogo = gen.addJogo
                    (
                        rs.getString("nome_jogo"),
                        rs.getString("regiao"),
                        rs.getInt("ano")
                    );
                    jogos.add(jogo);
                }
            }
        return jogos;
    }
}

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
    
    public void inserirGeracao(){}
    
    public void removerGeracao(){}
    
    public void listarTodos(){} // vai listar todos os jogos e suas respectivas gerações
    // o jogo pode estar em uma geração

    public void inserirJogo(Geracao jogo) throws SQLException
    {
        String sql = "INSERT INTO Jogo (nome_jogo, regiao, ano, id_gen) VALUES (?, ?, ?, ?)";
        
    }

    public boolean removerJogo(String nome) {
        for(int i = 0; i < jogos.size(); i++) {
            if(jogos.get(i).getNome().equalsIgnoreCase(nome)) {
                jogos.remove(i);
                return true;
            }
        }
        return false;
    }

    
}

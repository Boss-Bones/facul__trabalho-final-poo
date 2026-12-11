package src.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory 
{
    private static final String URL = "jdbc:postgresql://100.118.251.102:5432/pokedex";
    private static final String USUARIO = "postgres";
    private static final String SENHA = "sua_senha";

    public static Connection getConnection() 
    {
        try 
        {
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } 
        catch (SQLException e) 
        {
            throw new RuntimeException("Erro ao conectar ao PostgreSQL: " + e.getMessage(), e);
        }
    }
}
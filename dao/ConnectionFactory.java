package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory 
{
    private static final String URL = "jdbc:postgresql://localhost:5432/pokedex";
    private static final String USER = "postgres";
    private static final String PASS = "sua_senha";

    public static Connection getConnection() 
    {
        try 
        {
            return DriverManager.getConnection(URL, USER, PASS);
        } 
        catch (SQLException e) 
        {
            throw new RuntimeException("Erro ao conectar ao PostgreSQL: " + e.getMessage(), e);
        }
    }
}
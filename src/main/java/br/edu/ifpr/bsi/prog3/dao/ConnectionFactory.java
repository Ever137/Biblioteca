package br.edu.ifpr.bsi.prog3.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    
    // Configurações do Banco de Dados MySQL
    private static final String URL = "jdbc:mysql://localhost:3306/db_biblioteca";
    private static final String USER = "root"; 
    private static final String PASSWORD = "Rb@admin01"; 
    
    public static Connection getConnection() throws SQLException {
        // Tenta estabelecer a conexão com o banco de dados
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
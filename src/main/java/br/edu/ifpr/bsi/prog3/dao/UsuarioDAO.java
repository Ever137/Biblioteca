/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifpr.bsi.prog3.dao;

import br.edu.ifpr.bsi.prog3.model.Usuario;
import java.sql.*;

/**
 *
 * @author anton
 */
public class UsuarioDAO {
    
    
    public Usuario validarLogin(String login, String senha) throws Exception {
        
        String sql =  "SELECT * FROM usuarios WHERE login = ? AND senha =  ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, login);
            ps.setString(2, senha);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario();
                    u.setId(rs.getInt("id"));
                    u.setLogin(rs.getString("login"));
                    u.setSenha(rs.getString("senha"));
                    u.setAdmin(rs.getBoolean("admin"));
                    return u;
                }
            }
           
        } catch (SQLException e) {
            //throw new Exception("Erro de banco de dados na validação de login.", e);
            e.printStackTrace();
        }
        return null;
    }
    
}

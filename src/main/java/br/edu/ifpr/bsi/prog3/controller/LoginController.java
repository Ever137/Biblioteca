/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifpr.bsi.prog3.controller;

import br.edu.ifpr.bsi.prog3.dao.UsuarioDAO;
import br.edu.ifpr.bsi.prog3.model.Usuario;

/**
 *
 * @author anton
 */
public class LoginController {
    
    private final UsuarioDAO usuarioDAO;
    
    public LoginController() {
        this.usuarioDAO = new UsuarioDAO();
    }
    
    public Usuario autenticar(String login, String senha) throws Exception {
        if (login == null || login.trim().isEmpty() || senha == null || senha.trim().isEmpty()) {
            throw new IllegalArgumentException("Login e senha são obrigatórios.");
        }
        return usuarioDAO.validarLogin(login, senha);
    }
    
}

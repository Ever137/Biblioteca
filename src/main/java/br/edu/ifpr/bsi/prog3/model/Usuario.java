package br.edu.ifpr.bsi.prog3.model;

public class Usuario {
    private int id;
    private String login;
    private String senha;
    private boolean admin;
    
    // Getters e Setters (implemente todos)
    public String getLogin() { return login; }
    public String getSenha() { return senha; }
    
    // ... construtor, etc.

    public boolean isAdmin() {
        return admin;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public void setAdmin(boolean admin) {
        this.admin = admin;
    }
    
    
}
package br.edu.ifpr.bsi.prog3.biblioteca;

import br.edu.ifpr.bsi.prog3.view.TelaLogin; // Importa a tela de login
import javax.swing.SwingUtilities; // Importa utilitário Swing

public class Biblioteca {

    public static void main(String[] args) {
        
        // CORREÇÃO: Remover "Hello World!" e garantir que o código Swing rode na Thread de Eventos
        
        SwingUtilities.invokeLater(() -> {
            try {
                // 1. Instancia a Tela de Login
                TelaLogin telaLogin = new TelaLogin(); 
                
                // 2. Centraliza a tela (Boa prática)
                telaLogin.setLocationRelativeTo(null); 
                
                // 3. Torna a tela visível
                telaLogin.setVisible(true); 
                
            } catch (Exception e) {
                // Opcional: Exibir erro fatal aqui se a tela não abrir
                
            }
        });
    }
}
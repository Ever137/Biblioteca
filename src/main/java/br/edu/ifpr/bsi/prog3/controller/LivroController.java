/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifpr.bsi.prog3.controller;

import br.edu.ifpr.bsi.prog3.dao.LivroDAO;
import br.edu.ifpr.bsi.prog3.model.Livro;
import java.util.List;

public class LivroController {
    
    private final LivroDAO livroDAO;

    public LivroController() {
        this.livroDAO = new LivroDAOImpl(); // Instancia a implementação MySQL
    }
    
    public void salvar(Livro livro) throws Exception {
        // Validação (exemplo de regra de negócio Nível C)
        if (livro.getTitulo() == null || livro.getTitulo().trim().isEmpty()) {
            throw new IllegalArgumentException("O título é obrigatório.");
        }
        
        if (livro.getId() == 0) {
            livroDAO.adicionar(livro);
        } else {
            livroDAO.atualizar(livro); 
        }
    }
    
    public List<Livro> buscarTodos() throws Exception {
        return livroDAO.listarTodos();
    }
    
    public void excluir(int idLivro) throws Exception {
        livroDAO.excluir(idLivro);
    }

    public void alternarDisponibilidade(Livro livro) throws Exception {
        boolean novoStatus = !livro.isDisponivel();
        livroDAO.atualizarDisponibilidade(livro.getId(), novoStatus); 
        livro.setDisponivel(novoStatus);
    }
    
    
    
}

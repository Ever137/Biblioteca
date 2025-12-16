/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.edu.ifpr.bsi.prog3.dao;

import br.edu.ifpr.bsi.prog3.model.Livro;
import java.util.List;


public interface LivroDAO {
    
    void adicionar(Livro livro) throws Exception; 
    
    List<Livro> listarTodos() throws Exception; 
    
    Livro buscarPorId(int id) throws Exception;
    
    void atualizar(Livro livro) throws Exception;
    
    void excluir(int id) throws Exception; 
    
    // Funcionalidade de Negócio: Devolução/Empréstimo
    void atualizarDisponibilidade(int id, boolean disponivel) throws Exception;
    
    
}

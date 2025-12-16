package br.edu.ifpr.bsi.prog3.view;

import br.edu.ifpr.bsi.prog3.model.Livro; // Assumindo que este é o pacote correto
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author anton
 */
public class LivroTableModel extends AbstractTableModel {
    
    private final List<Livro> livros;
    // CORREÇÃO: Adicionando Gênero e Localização (7 colunas)
    private final String[] colunas = {"ID", "Título", "Autor", "ISBN", "Gênero", "Localização", "Disponível"};

    LivroTableModel(List<Livro> listaLivros) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int getColumnCount() { return colunas.length; } // Retorna 7
    @Override
    public String getColumnName(int column) { return colunas[column]; }
    @Override
    public int getRowCount() { return livros.size(); }
    
    public Livro getLivro(int rowIndex) { return livros.get(rowIndex); }
    
    public void recarregarTabela(List<Livro> novaLista) {
        this.livros.clear();
        this.livros.addAll(novaLista);
        fireTableDataChanged();
    }
    
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Livro livro = livros.get(rowIndex);
        switch (columnIndex) {
            case 0: return livro.getId();
            case 1: return livro.getTitulo();
            case 2: return livro.getAutor();
            case 3: return livro.getIsbn();
            case 4: return livro.getGenero();     // NOVO: Índice 4
            case 5: return livro.getLocalizacao(); // NOVO: Índice 5
            case 6: return livro.isDisponivel() ? "Sim" : "Não"; // Índice 6
            default: return null;
        }
    }
    
}
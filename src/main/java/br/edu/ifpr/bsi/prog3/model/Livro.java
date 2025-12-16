package br.edu.ifpr.bsi.prog3.model;

public class Livro {
    private int id;
    private String titulo;
    private String autor;
    private String isbn;
    
    // AÇÃO A: Adicionar os novos atributos para suportar o CRUD completo
    private String genero;
    private String localizacao;
    
    private boolean disponivel;

    // Construtor completo (Chamado no modo Edição ou no construtor de 4 parâmetros)
    public Livro(int id, String titulo, String autor, String isbn, String genero, String localizacao, boolean disponivel) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.genero = genero;
        this.localizacao = localizacao;
        this.disponivel = disponivel;
    }
    
    // Construtor para NOVO CADASTRO (ID é 0, campos opcionais são null)
    public Livro(String titulo, String autor, String isbn, String genero, String localizacao, boolean disponivel) {
        this(0, titulo, autor, isbn, genero, localizacao, disponivel);
    }
    
    // Construtor para novos cadastros (Chamado na TelaCadastroLivro se Gênero/Localizacao for nulo)
    public Livro(String titulo, String autor, String isbn, boolean disponivel) {
        // AÇÃO B: Chama o construtor completo, passando null para os campos opcionais.
        this(0, titulo, autor, isbn, null, null, disponivel);
    }
    
    
    // -----------------------------------------------------------------
    // GETTERS E SETTERS (AÇÃO D: Implementar a lógica correta e limpar)
    // -----------------------------------------------------------------
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; } // AÇÃO D
    
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; } // AÇÃO D
    
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; } // AÇÃO D (Corrigido o nome do parâmetro)
    
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; } // AÇÃO A
    
    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; } // AÇÃO A

    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }
    
    // AÇÃO C: Removida a duplicação e os métodos quebrados.
}
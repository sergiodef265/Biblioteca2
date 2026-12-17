package model;

/**
 * Classe de entidade (Model) que representa um Livro da biblioteca.
 * Pertence ao Módulo B (branch feature/modulo-b - Aluno B).
 *
 * Conceitos de POO usados:
 * - Encapsulamento: atributos privados (private)
 * - Construtores: vazio, sem ID (para inserir) e completo (para listar/editar)
 * - Métodos get e set: para ler e alterar os atributos
 */
public class Livro {

    // Atributos privados (correspondem às colunas da tabela 'livros')
    private int idLivro;
    private String titulo;
    private String autor;
    private String isbn;
    private String categoria;
    private int quantidade;

    // Construtor vazio
    public Livro() {
    }

    // Construtor sem ID (usado ao inserir um novo livro na BD)
    public Livro(String titulo, String autor, String isbn, String categoria, int quantidade) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.categoria = categoria;
        this.quantidade = quantidade;
    }

    // Construtor completo (usado ao listar da BD ou atualizar)
    public Livro(int idLivro, String titulo, String autor, String isbn, String categoria, int quantidade) {
        this.idLivro = idLivro;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.categoria = categoria;
        this.quantidade = quantidade;
    }

    // Métodos GET e SET

    public int getIdLivro() {
        return idLivro;
    }

    public void setIdLivro(int idLivro) {
        this.idLivro = idLivro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    // Representação em texto do objeto Livro
    @Override
    public String toString() {
        return idLivro + " - " + titulo;
    }
}

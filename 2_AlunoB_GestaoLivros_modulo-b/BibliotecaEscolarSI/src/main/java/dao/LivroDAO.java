package dao;

import conexao.ConexaoBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Livro;

/**
 * Classe DAO (Data Access Object) para a tabela 'livros'.
 * Pertence ao Módulo B (branch feature/modulo-b - Aluno B).
 *
 * Contém as operações CRUD (Inserir, Listar, Pesquisar, Atualizar e Eliminar)
 * usando PreparedStatement.
 */
public class LivroDAO {

    /**
     * CREATE: Insere um novo livro na tabela 'livros'.
     */
    public void inserir(Livro livro) throws SQLException {
        String sql = "INSERT INTO livros (titulo, autor, isbn, categoria, quantidade) VALUES (?, ?, ?, ?, ?)";

        Connection conn = ConexaoBD.obterConexao();
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setString(1, livro.getTitulo());
        stmt.setString(2, livro.getAutor());
        stmt.setString(3, livro.getIsbn());
        stmt.setString(4, livro.getCategoria());
        stmt.setInt(5, livro.getQuantidade());

        stmt.executeUpdate();
        stmt.close();
        conn.close();
    }

    /**
     * READ: Lista todos os livros da tabela 'livros' ordenados pelo título.
     */
    public List<Livro> listarTodos() throws SQLException {
        List<Livro> lista = new ArrayList<>();
        String sql = "SELECT id_livro, titulo, autor, isbn, categoria, quantidade FROM livros ORDER BY titulo";

        Connection conn = ConexaoBD.obterConexao();
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Livro lv = new Livro(
                    rs.getInt("id_livro"),
                    rs.getString("titulo"),
                    rs.getString("autor"),
                    rs.getString("isbn"),
                    rs.getString("categoria"),
                    rs.getInt("quantidade")
            );
            lista.add(lv);
        }

        rs.close();
        stmt.close();
        conn.close();
        return lista;
    }

    /**
     * READ (Pesquisa): Procura livros por título, autor, ISBN ou categoria.
     */
    public List<Livro> pesquisar(String texto) throws SQLException {
        List<Livro> lista = new ArrayList<>();
        String sql = "SELECT id_livro, titulo, autor, isbn, categoria, quantidade FROM livros "
                   + "WHERE titulo LIKE ? OR autor LIKE ? OR isbn LIKE ? OR categoria LIKE ? "
                   + "ORDER BY titulo";

        Connection conn = ConexaoBD.obterConexao();
        PreparedStatement stmt = conn.prepareStatement(sql);

        String filtro = "%" + texto + "%";
        stmt.setString(1, filtro);
        stmt.setString(2, filtro);
        stmt.setString(3, filtro);
        stmt.setString(4, filtro);

        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            Livro lv = new Livro(
                    rs.getInt("id_livro"),
                    rs.getString("titulo"),
                    rs.getString("autor"),
                    rs.getString("isbn"),
                    rs.getString("categoria"),
                    rs.getInt("quantidade")
            );
            lista.add(lv);
        }

        rs.close();
        stmt.close();
        conn.close();
        return lista;
    }

    /**
     * UPDATE: Atualiza os dados de um livro existente pelo seu id_livro.
     */
    public void atualizar(Livro livro) throws SQLException {
        String sql = "UPDATE livros SET titulo = ?, autor = ?, isbn = ?, categoria = ?, quantidade = ? "
                   + "WHERE id_livro = ?";

        Connection conn = ConexaoBD.obterConexao();
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setString(1, livro.getTitulo());
        stmt.setString(2, livro.getAutor());
        stmt.setString(3, livro.getIsbn());
        stmt.setString(4, livro.getCategoria());
        stmt.setInt(5, livro.getQuantidade());
        stmt.setInt(6, livro.getIdLivro());

        stmt.executeUpdate();
        stmt.close();
        conn.close();
    }

    /**
     * DELETE: Elimina um livro da base de dados pelo seu id_livro.
     */
    public void eliminar(int idLivro) throws SQLException {
        String sql = "DELETE FROM livros WHERE id_livro = ?";

        Connection conn = ConexaoBD.obterConexao();
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setInt(1, idLivro);

        stmt.executeUpdate();
        stmt.close();
        conn.close();
    }
}

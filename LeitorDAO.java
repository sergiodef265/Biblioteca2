package dao;

import conexao.ConexaoBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Leitor;

/**
 * Classe DAO (Data Access Object) para a tabela 'leitores'.
 * Pertence ao Módulo A (branch feature/modulo-a - Aluno A).
 *
 * Contém as operações CRUD (Inserir, Listar, Pesquisar, Atualizar e Eliminar)
 * usando PreparedStatement (evita SQL Injection).
 */
public class LeitorDAO {

    /**
     * CREATE: Insere um novo leitor na tabela 'leitores'.
     */
    public void inserir(Leitor leitor) throws SQLException {
        String sql = "INSERT INTO leitores (nome, email, telefone, turma) VALUES (?, ?, ?, ?)";

        // Abre a ligação à BD e prepara o comando SQL
        Connection conn = ConexaoBD.obterConexao();
        PreparedStatement stmt = conn.prepareStatement(sql);

        // Preenche cada '?' pela respetiva ordem
        stmt.setString(1, leitor.getNome());
        stmt.setString(2, leitor.getEmail());
        stmt.setString(3, leitor.getTelefone());
        stmt.setString(4, leitor.getTurma());

        // Executa o INSERT e fecha os recursos
        stmt.executeUpdate();
        stmt.close();
        conn.close();
    }

    /**
     * READ: Lista todos os leitores da tabela 'leitores' ordenados pelo nome.
     */
    public List<Leitor> listarTodos() throws SQLException {
        List<Leitor> lista = new ArrayList<>();
        String sql = "SELECT id_leitor, nome, email, telefone, turma FROM leitores ORDER BY nome";

        Connection conn = ConexaoBD.obterConexao();
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        // Percorre cada linha devolvida pelo SELECT e cria um objeto Leitor
        while (rs.next()) {
            Leitor l = new Leitor(
                    rs.getInt("id_leitor"),
                    rs.getString("nome"),
                    rs.getString("email"),
                    rs.getString("telefone"),
                    rs.getString("turma")
            );
            lista.add(l);
        }

        rs.close();
        stmt.close();
        conn.close();
        return lista;
    }

    /**
     * READ (Pesquisa): Procura leitores cujo nome, email ou turma contenha o texto escrito.
     */
    public List<Leitor> pesquisar(String texto) throws SQLException {
        List<Leitor> lista = new ArrayList<>();
        String sql = "SELECT id_leitor, nome, email, telefone, turma FROM leitores "
                   + "WHERE nome LIKE ? OR email LIKE ? OR turma LIKE ? ORDER BY nome";

        Connection conn = ConexaoBD.obterConexao();
        PreparedStatement stmt = conn.prepareStatement(sql);

        // Os sinais '%' permitem encontrar o texto em qualquer parte da palavra
        String filtro = "%" + texto + "%";
        stmt.setString(1, filtro);
        stmt.setString(2, filtro);
        stmt.setString(3, filtro);

        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            Leitor l = new Leitor(
                    rs.getInt("id_leitor"),
                    rs.getString("nome"),
                    rs.getString("email"),
                    rs.getString("telefone"),
                    rs.getString("turma")
            );
            lista.add(l);
        }

        rs.close();
        stmt.close();
        conn.close();
        return lista;
    }

    /**
     * UPDATE: Atualiza os dados de um leitor existente (identificado pelo id_leitor).
     */
    public void atualizar(Leitor leitor) throws SQLException {
        String sql = "UPDATE leitores SET nome = ?, email = ?, telefone = ?, turma = ? WHERE id_leitor = ?";

        Connection conn = ConexaoBD.obterConexao();
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setString(1, leitor.getNome());
        stmt.setString(2, leitor.getEmail());
        stmt.setString(3, leitor.getTelefone());
        stmt.setString(4, leitor.getTurma());
        stmt.setInt(5, leitor.getIdLeitor());

        stmt.executeUpdate();
        stmt.close();
        conn.close();
    }

    /**
     * DELETE: Elimina um leitor pelo seu id_leitor.
     */
    public void eliminar(int idLeitor) throws SQLException {
        String sql = "DELETE FROM leitores WHERE id_leitor = ?";

        Connection conn = ConexaoBD.obterConexao();
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setInt(1, idLeitor);

        stmt.executeUpdate();
        stmt.close();
        conn.close();
    }
}

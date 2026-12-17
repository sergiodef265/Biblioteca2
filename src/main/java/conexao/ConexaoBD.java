package conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe responsável por estabelecer a ligação JDBC à base de dados MySQL.
 * Faz parte do Tronco Comum (Fase 1 - branch main).
 */
public class ConexaoBD {

    // Endereço da base de dados MySQL local (porta 3306, BD biblioteca_escolar)
    private static final String URL =
            "jdbc:mysql://localhost:3306/biblioteca_escolar?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    // Credenciais locais do MySQL (padrão XAMPP: utilizador "root" e palavra-passe vazia)
    private static final String UTILIZADOR = "root";
    private static final String PALAVRA_PASSE = "";

    /**
     * Abre e devolve uma ligação ativa à base de dados MySQL.
     *
     * @return Objeto Connection pronto a executar comandos SQL.
     * @throws SQLException Se o MySQL estiver desligado ou os dados estiverem incorretos.
     */
    public static Connection obterConexao() throws SQLException {
        // O DriverManager usa o mysql-connector-j do pom.xml para ligar ao MySQL
        return DriverManager.getConnection(URL, UTILIZADOR, PALAVRA_PASSE);
    }

    /**
     * Testa se a ligação à base de dados está a funcionar.
     *
     * @return true se conseguiu ligar, false se deu erro.
     */
    public static boolean testarConexao() {
        try {
            Connection conn = obterConexao(); // Tenta abrir a ligação
            conn.close();                     // Fecha logo a ligação de teste
            return true;                      // Ligação funcionou!
        } catch (SQLException e) {
            // Mostra o erro na consola do NetBeans para ajudar a resolver
            System.out.println("Erro ao ligar à BD: " + e.getMessage());
            return false;
        }
    }
}

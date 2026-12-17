package view;

import dao.LivroDAO;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import model.Livro;

/**
 * Interface gráfica (Java Swing) do Módulo B — Gestão de Livros.
 * Pertence à branch feature/modulo-b (Aluno B).
 *
 * Permite Inserir, Listar, Pesquisar, Atualizar e Eliminar livros,
 * validando campos vazios e números inteiros antes de gravar na BD.
 */
public class GestaoLivros extends JFrame {

    // Objeto DAO que comunica com a tabela 'livros' no MySQL
    private LivroDAO livroDAO = new LivroDAO();

    // Componentes do formulário
    private JTextField txtId;
    private JTextField txtTitulo;
    private JTextField txtAutor;
    private JTextField txtIsbn;
    private JComboBox<String> cmbCategoria;
    private JTextField txtQuantidade;

    // Campo de pesquisa
    private JTextField txtPesquisa;

    // Tabela de listagem e o seu modelo
    private JTable tabelaLivros;
    private DefaultTableModel modeloTabela;

    /**
     * Construtor da janela: desenha a interface e carrega os livros existentes na BD.
     */
    public GestaoLivros() {
        // 1. Configurações básicas da janela
        setTitle("Módulo B - Gestão de Livros");
        setSize(840, 580);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 2. Painel do formulário (NORTH) com GridLayout de 6 linhas e 2 colunas
        JPanel painelSuperior = new JPanel(new BorderLayout(5, 5));
        painelSuperior.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));

        JPanel painelFormulario = new JPanel(new GridLayout(6, 2, 8, 8));
        painelFormulario.setBorder(BorderFactory.createTitledBorder("Dados do Livro"));

        txtId = new JTextField();
        txtId.setEditable(false);
        txtTitulo = new JTextField();
        txtAutor = new JTextField();
        txtIsbn = new JTextField();
        cmbCategoria = new JComboBox<>(new String[]{
            "Literatura", "Informática", "Ciências", "História", "Banda Desenhada", "Outro"
        });
        txtQuantidade = new JTextField("1");

        painelFormulario.add(new JLabel("ID (automático):"));
        painelFormulario.add(txtId);
        painelFormulario.add(new JLabel("Título:"));
        painelFormulario.add(txtTitulo);
        painelFormulario.add(new JLabel("Autor:"));
        painelFormulario.add(txtAutor);
        painelFormulario.add(new JLabel("ISBN:"));
        painelFormulario.add(txtIsbn);
        painelFormulario.add(new JLabel("Categoria:"));
        painelFormulario.add(cmbCategoria);
        painelFormulario.add(new JLabel("Quantidade:"));
        painelFormulario.add(txtQuantidade);

        // 3. Painel de botões CRUD
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        JButton btnInserir = new JButton("Inserir");
        JButton btnAtualizar = new JButton("Atualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpar = new JButton("Limpar");
        JButton btnFechar = new JButton("Fechar");

        painelBotoes.add(btnInserir);
        painelBotoes.add(btnAtualizar);
        painelBotoes.add(btnEliminar);
        painelBotoes.add(btnLimpar);
        painelBotoes.add(btnFechar);

        painelSuperior.add(painelFormulario, BorderLayout.CENTER);
        painelSuperior.add(painelBotoes, BorderLayout.SOUTH);
        add(painelSuperior, BorderLayout.NORTH);

        // 4. Painel central com pesquisa e JTable
        JPanel painelCentro = new JPanel(new BorderLayout(8, 8));
        painelCentro.setBorder(BorderFactory.createEmptyBorder(0, 15, 10, 15));

        JPanel painelPesquisa = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        painelPesquisa.add(new JLabel("Pesquisar (Título, Autor, ISBN ou Categoria):"));
        txtPesquisa = new JTextField(20);
        JButton btnPesquisar = new JButton("Pesquisar");
        JButton btnTodos = new JButton("Mostrar Todos");

        painelPesquisa.add(txtPesquisa);
        painelPesquisa.add(btnPesquisar);
        painelPesquisa.add(btnTodos);
        painelCentro.add(painelPesquisa, BorderLayout.NORTH);

        String[] colunas = {"ID", "Título", "Autor", "ISBN", "Categoria", "Quantidade"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaLivros = new JTable(modeloTabela);
        painelCentro.add(new JScrollPane(tabelaLivros), BorderLayout.CENTER);
        add(painelCentro, BorderLayout.CENTER);

        // 5. Eventos dos botões e clique na tabela
        btnInserir.addActionListener(e -> inserirLivro());
        btnAtualizar.addActionListener(e -> atualizarLivro());
        btnEliminar.addActionListener(e -> eliminarLivro());
        btnLimpar.addActionListener(e -> limparCampos());
        btnFechar.addActionListener(e -> dispose());

        btnPesquisar.addActionListener(e -> pesquisarLivros());
        btnTodos.addActionListener(e -> {
            txtPesquisa.setText("");
            carregarTabela();
        });

        tabelaLivros.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                preencherFormulario();
            }
        });

        // 6. Carrega a lista inicial de livros
        carregarTabela();
    }

    /**
     * Valida campos vazios e confirma se a quantidade é um número inteiro >= 0.
     */
    private boolean validarCampos() {
        if (txtTitulo.getText().trim().isEmpty()
                || txtAutor.getText().trim().isEmpty()
                || txtIsbn.getText().trim().isEmpty()
                || txtQuantidade.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Preencha todos os campos antes de gravar!",
                    "Campos Vazios",
                    JOptionPane.WARNING_MESSAGE
            );
            return false;
        }

        // Verifica se o campo Quantidade tem um número inteiro válido
        try {
            int qtd = Integer.parseInt(txtQuantidade.getText().trim());
            if (qtd < 0) {
                JOptionPane.showMessageDialog(this, "A quantidade não pode ser negativa!");
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "A quantidade deve ser um número inteiro (ex.: 3).");
            return false;
        }

        return true;
    }

    /**
     * CREATE: Insere um novo livro na base de dados.
     */
    private void inserirLivro() {
        if (!validarCampos()) {
            return;
        }

        Livro livro = new Livro(
                txtTitulo.getText().trim(),
                txtAutor.getText().trim(),
                txtIsbn.getText().trim(),
                (String) cmbCategoria.getSelectedItem(),
                Integer.parseInt(txtQuantidade.getText().trim())
        );

        try {
            livroDAO.inserir(livro);
            JOptionPane.showMessageDialog(this, "Livro inserido com sucesso!");
            limparCampos();
            carregarTabela();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao inserir livro (verifique se o ISBN já existe):\n" + e.getMessage(),
                    "Erro SQL",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * READ: Lista todos os livros na JTable.
     */
    private void carregarTabela() {
        modeloTabela.setRowCount(0);

        try {
            List<Livro> lista = livroDAO.listarTodos();
            for (Livro lv : lista) {
                modeloTabela.addRow(new Object[]{
                    lv.getIdLivro(),
                    lv.getTitulo(),
                    lv.getAutor(),
                    lv.getIsbn(),
                    lv.getCategoria(),
                    lv.getQuantidade()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar livros:\n" + e.getMessage(),
                    "Erro de Ligação",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * READ (Pesquisa): Filtra a JTable pelo texto escrito.
     */
    private void pesquisarLivros() {
        String texto = txtPesquisa.getText().trim();
        modeloTabela.setRowCount(0);

        try {
            List<Livro> lista = livroDAO.pesquisar(texto);
            for (Livro lv : lista) {
                modeloTabela.addRow(new Object[]{
                    lv.getIdLivro(),
                    lv.getTitulo(),
                    lv.getAutor(),
                    lv.getIsbn(),
                    lv.getCategoria(),
                    lv.getQuantidade()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao pesquisar livros:\n" + e.getMessage(),
                    "Erro SQL",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * UPDATE: Atualiza os dados do livro selecionado na tabela.
     */
    private void atualizarLivro() {
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione primeiro um livro na tabela para atualizar.");
            return;
        }
        if (!validarCampos()) {
            return;
        }

        Livro livro = new Livro(
                Integer.parseInt(txtId.getText().trim()),
                txtTitulo.getText().trim(),
                txtAutor.getText().trim(),
                txtIsbn.getText().trim(),
                (String) cmbCategoria.getSelectedItem(),
                Integer.parseInt(txtQuantidade.getText().trim())
        );

        try {
            livroDAO.atualizar(livro);
            JOptionPane.showMessageDialog(this, "Livro atualizado com sucesso!");
            limparCampos();
            carregarTabela();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao atualizar livro:\n" + e.getMessage(),
                    "Erro SQL",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * DELETE: Pede confirmação e elimina o livro selecionado.
     */
    private void eliminarLivro() {
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione primeiro um livro na tabela para eliminar.");
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Tem a certeza que deseja eliminar este livro?",
                "Confirmar Eliminação",
                JOptionPane.YES_NO_OPTION
        );

        if (resposta == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(txtId.getText().trim());
            try {
                livroDAO.eliminar(id);
                JOptionPane.showMessageDialog(this, "Livro eliminado com sucesso!");
                limparCampos();
                carregarTabela();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(
                        this,
                        "Não foi possível eliminar o livro (pode ter empréstimos associados):\n" + e.getMessage(),
                        "Erro SQL",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    /**
     * Preenche o formulário com os valores da linha selecionada na JTable.
     */
    private void preencherFormulario() {
        int linha = tabelaLivros.getSelectedRow();
        if (linha >= 0) {
            txtId.setText(tabelaLivros.getValueAt(linha, 0).toString());
            txtTitulo.setText(tabelaLivros.getValueAt(linha, 1).toString());
            txtAutor.setText(tabelaLivros.getValueAt(linha, 2).toString());
            txtIsbn.setText(tabelaLivros.getValueAt(linha, 3).toString());
            cmbCategoria.setSelectedItem(tabelaLivros.getValueAt(linha, 4).toString());
            txtQuantidade.setText(tabelaLivros.getValueAt(linha, 5).toString());
        }
    }

    /**
     * Limpa os campos do formulário.
     */
    private void limparCampos() {
        txtId.setText("");
        txtTitulo.setText("");
        txtAutor.setText("");
        txtIsbn.setText("");
        cmbCategoria.setSelectedIndex(0);
        txtQuantidade.setText("1");
        tabelaLivros.clearSelection();
    }
}

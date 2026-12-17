package view;

import dao.LeitorDAO;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import model.Leitor;

/**
 * Interface gráfica (Java Swing) do Módulo A — Gestão de Leitores.
 * Pertence à branch feature/modulo-a (Aluno A).
 *
 * Permite Inserir, Listar, Pesquisar, Atualizar e Eliminar leitores,
 * validando campos vazios antes de gravar na base de dados.
 */
public class GestaoLeitores extends JFrame {

    // Objeto DAO que faz a comunicação com a tabela 'leitores' no MySQL
    private LeitorDAO leitorDAO = new LeitorDAO();

    // Campos de texto do formulário
    private JTextField txtId;
    private JTextField txtNome;
    private JTextField txtEmail;
    private JTextField txtTelefone;
    private JTextField txtTurma;

    // Campo de pesquisa
    private JTextField txtPesquisa;

    // Tabela para listar os leitores e o seu modelo de dados
    private JTable tabelaLeitores;
    private DefaultTableModel modeloTabela;

    /**
     * Construtor da janela: cria a interface e carrega logo os leitores da BD.
     */
    public GestaoLeitores() {
        // 1. Configurações básicas da janela
        setTitle("Módulo A - Gestão de Leitores");
        setSize(800, 560);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Fecha só esta janela
        setLocationRelativeTo(null);                       // Centra no ecrã
        setLayout(new BorderLayout(10, 10));

        // 2. Painel do formulário (NORTH) com GridLayout de 5 linhas e 2 colunas
        JPanel painelSuperior = new JPanel(new BorderLayout(5, 5));
        painelSuperior.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));

        JPanel painelFormulario = new JPanel(new GridLayout(5, 2, 8, 8));
        painelFormulario.setBorder(BorderFactory.createTitledBorder("Dados do Leitor"));

        txtId = new JTextField();
        txtId.setEditable(false); // O ID é automático na BD, o utilizador não escreve aqui
        txtNome = new JTextField();
        txtEmail = new JTextField();
        txtTelefone = new JTextField();
        txtTurma = new JTextField();

        painelFormulario.add(new JLabel("ID (automático):"));
        painelFormulario.add(txtId);
        painelFormulario.add(new JLabel("Nome:"));
        painelFormulario.add(txtNome);
        painelFormulario.add(new JLabel("Email:"));
        painelFormulario.add(txtEmail);
        painelFormulario.add(new JLabel("Telefone:"));
        painelFormulario.add(txtTelefone);
        painelFormulario.add(new JLabel("Turma:"));
        painelFormulario.add(txtTurma);

        // 3. Painel de botões CRUD (FlowLayout coloca os botões lado a lado)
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

        // 4. Painel central com barra de pesquisa e tabela (JTable)
        JPanel painelCentro = new JPanel(new BorderLayout(8, 8));
        painelCentro.setBorder(BorderFactory.createEmptyBorder(0, 15, 10, 15));

        // Barra de pesquisa
        JPanel painelPesquisa = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        painelPesquisa.add(new JLabel("Pesquisar (Nome, Email ou Turma):"));
        txtPesquisa = new JTextField(22);
        JButton btnPesquisar = new JButton("Pesquisar");
        JButton btnTodos = new JButton("Mostrar Todos");

        painelPesquisa.add(txtPesquisa);
        painelPesquisa.add(btnPesquisar);
        painelPesquisa.add(btnTodos);
        painelCentro.add(painelPesquisa, BorderLayout.NORTH);

        // Definição das colunas da JTable (sem permitir editar diretamente nas células)
        String[] colunas = {"ID", "Nome", "Email", "Telefone", "Turma"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaLeitores = new JTable(modeloTabela);
        JScrollPane scrollTabela = new JScrollPane(tabelaLeitores);
        painelCentro.add(scrollTabela, BorderLayout.CENTER);
        add(painelCentro, BorderLayout.CENTER);

        // 5. Eventos dos botões e do clique na tabela
        btnInserir.addActionListener(e -> inserirLeitor());
        btnAtualizar.addActionListener(e -> atualizarLeitor());
        btnEliminar.addActionListener(e -> eliminarLeitor());
        btnLimpar.addActionListener(e -> limparCampos());
        btnFechar.addActionListener(e -> dispose());

        btnPesquisar.addActionListener(e -> pesquisarLeitores());
        btnTodos.addActionListener(e -> {
            txtPesquisa.setText("");
            carregarTabela();
        });

        // Quando o utilizador clica numa linha da tabela, copia os dados para o formulário
        tabelaLeitores.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                preencherFormulario();
            }
        });

        // 6. Carrega a tabela assim que a janela abre
        carregarTabela();
    }

    /**
     * Validação básica: verifica se algum campo obrigatório ficou vazio.
     */
    private boolean validarCampos() {
        if (txtNome.getText().trim().isEmpty()
                || txtEmail.getText().trim().isEmpty()
                || txtTelefone.getText().trim().isEmpty()
                || txtTurma.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Preencha todos os campos (Nome, Email, Telefone e Turma) antes de gravar!",
                    "Campos Vazios",
                    JOptionPane.WARNING_MESSAGE
            );
            return false;
        }
        return true;
    }

    /**
     * CREATE: Valida os campos, cria o objeto Leitor e envia para o LeitorDAO inserir.
     */
    private void inserirLeitor() {
        if (!validarCampos()) {
            return;
        }

        // Cria o objeto Leitor com os textos escritos pelo utilizador
        Leitor leitor = new Leitor(
                txtNome.getText().trim(),
                txtEmail.getText().trim(),
                txtTelefone.getText().trim(),
                txtTurma.getText().trim()
        );

        try {
            leitorDAO.inserir(leitor);
            JOptionPane.showMessageDialog(this, "Leitor inserido com sucesso!");
            limparCampos();
            carregarTabela();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao inserir leitor (verifique se o email já existe):\n" + e.getMessage(),
                    "Erro SQL",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * READ: Vai buscar todos os leitores à BD e mostra-os na JTable.
     */
    private void carregarTabela() {
        modeloTabela.setRowCount(0); // Limpa as linhas atuais da tabela

        try {
            List<Leitor> lista = leitorDAO.listarTodos();
            for (Leitor l : lista) {
                modeloTabela.addRow(new Object[]{
                    l.getIdLeitor(),
                    l.getNome(),
                    l.getEmail(),
                    l.getTelefone(),
                    l.getTurma()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar leitores:\n" + e.getMessage(),
                    "Erro de Ligação",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * READ (Pesquisa): Filtra a JTable usando o texto escrito na caixa de pesquisa.
     */
    private void pesquisarLeitores() {
        String texto = txtPesquisa.getText().trim();
        modeloTabela.setRowCount(0);

        try {
            List<Leitor> lista = leitorDAO.pesquisar(texto);
            for (Leitor l : lista) {
                modeloTabela.addRow(new Object[]{
                    l.getIdLeitor(),
                    l.getNome(),
                    l.getEmail(),
                    l.getTelefone(),
                    l.getTurma()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao pesquisar leitores:\n" + e.getMessage(),
                    "Erro SQL",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * UPDATE: Atualiza na BD o leitor que está selecionado na tabela.
     */
    private void atualizarLeitor() {
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione primeiro um leitor na tabela para atualizar.");
            return;
        }
        if (!validarCampos()) {
            return;
        }

        Leitor leitor = new Leitor(
                Integer.parseInt(txtId.getText().trim()),
                txtNome.getText().trim(),
                txtEmail.getText().trim(),
                txtTelefone.getText().trim(),
                txtTurma.getText().trim()
        );

        try {
            leitorDAO.atualizar(leitor);
            JOptionPane.showMessageDialog(this, "Leitor atualizado com sucesso!");
            limparCampos();
            carregarTabela();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao atualizar leitor:\n" + e.getMessage(),
                    "Erro SQL",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * DELETE: Pede confirmação e elimina da BD o leitor selecionado.
     */
    private void eliminarLeitor() {
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione primeiro um leitor na tabela para eliminar.");
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Tem a certeza que deseja eliminar este leitor?",
                "Confirmar Eliminação",
                JOptionPane.YES_NO_OPTION
        );

        if (resposta == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(txtId.getText().trim());
            try {
                leitorDAO.eliminar(id);
                JOptionPane.showMessageDialog(this, "Leitor eliminado com sucesso!");
                limparCampos();
                carregarTabela();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(
                        this,
                        "Não foi possível eliminar o leitor (pode ter empréstimos associados):\n" + e.getMessage(),
                        "Erro SQL",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    /**
     * Copia os dados da linha clicada na JTable para as caixas de texto do formulário.
     */
    private void preencherFormulario() {
        int linha = tabelaLeitores.getSelectedRow();
        if (linha >= 0) {
            txtId.setText(tabelaLeitores.getValueAt(linha, 0).toString());
            txtNome.setText(tabelaLeitores.getValueAt(linha, 1).toString());
            txtEmail.setText(tabelaLeitores.getValueAt(linha, 2).toString());
            txtTelefone.setText(tabelaLeitores.getValueAt(linha, 3).toString());
            txtTurma.setText(tabelaLeitores.getValueAt(linha, 4).toString());
        }
    }

    /**
     * Limpa todas as caixas de texto do formulário.
     */
    private void limparCampos() {
        txtId.setText("");
        txtNome.setText("");
        txtEmail.setText("");
        txtTelefone.setText("");
        txtTurma.setText("");
        tabelaLeitores.clearSelection();
    }
}

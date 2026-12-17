package view;

import conexao.ConexaoBD;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Janela de Menu Principal da aplicação Biblioteca Escolar.
 *
 * Faz parte do Tronco Comum (Fase 1 - branch main).
 * Cada botão já abre a respetiva janela do módulo para evitar conflitos
 * quando os 3 alunos fizerem o merge das suas branches na Fase 3.
 */
public class MenuPrincipal extends JFrame {

    // Botões principais do menu
    private JButton btnLeitores;
    private JButton btnLivros;
    private JButton btnEmprestimos;
    private JButton btnTestarBD;
    private JButton btnSair;

    /**
     * Construtor do Menu Principal: configura a janela e adiciona os componentes.
     */
    public MenuPrincipal() {
        // 1. Configurações básicas da janela
        setTitle("Biblioteca Escolar - Menu Principal");
        setSize(500, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Fecha toda a aplicação ao clicar no X
        setLocationRelativeTo(null);                    // Centra a janela no ecrã
        setLayout(new BorderLayout(10, 10));

        // 2. Título no topo (NORTH)
        JLabel lblTitulo = new JLabel("Sistema de Informação - Biblioteca Escolar", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
        add(lblTitulo, BorderLayout.NORTH);

        // 3. Painel central com os 3 botões dos módulos (GridLayout de 3 linhas e 1 coluna)
        JPanel painelBotoes = new JPanel(new GridLayout(3, 1, 10, 15));
        painelBotoes.setBorder(BorderFactory.createEmptyBorder(15, 60, 15, 60));

        btnLeitores = new JButton("Gestão de Leitores (Módulo A)");
        btnLeitores.setFont(new Font("Arial", Font.BOLD, 14));

        btnLivros = new JButton("Gestão de Livros (Módulo B)");
        btnLivros.setFont(new Font("Arial", Font.BOLD, 14));

        btnEmprestimos = new JButton("Gestão de Empréstimos (Módulo C)");
        btnEmprestimos.setFont(new Font("Arial", Font.BOLD, 14));

        painelBotoes.add(btnLeitores);
        painelBotoes.add(btnLivros);
        painelBotoes.add(btnEmprestimos);
        add(painelBotoes, BorderLayout.CENTER);

        // 4. Painel inferior (SOUTH) com botão para testar a BD e botão Sair
        JPanel painelRodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        btnTestarBD = new JButton("Testar Ligação à BD");
        btnSair = new JButton("Sair");

        painelRodape.add(btnTestarBD);
        painelRodape.add(btnSair);
        add(painelRodape, BorderLayout.SOUTH);

        // 5. Ligar cada botão à sua ação (eventos de clique)
        btnLeitores.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                btnLeitoresActionPerformed(evt);
            }
        });

        btnLivros.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                btnLivrosActionPerformed(evt);
            }
        });

        btnEmprestimos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                btnEmprestimosActionPerformed(evt);
            }
        });

        btnTestarBD.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                testarLigacaoBD();
            }
        });

        btnSair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                System.exit(0); // Encerra o programa
            }
        });
    }

    /**
     * Abre a janela do Módulo A (Gestão de Leitores).
     */
    private void btnLeitoresActionPerformed(ActionEvent evt) {
        new GestaoLeitores().setVisible(true);
    }

    /**
     * Abre a janela do Módulo B (Gestão de Livros).
     */
    private void btnLivrosActionPerformed(ActionEvent evt) {
        new GestaoLivros().setVisible(true);
    }

    /**
     * Abre a janela do Módulo C (Gestão de Empréstimos).
     */
    private void btnEmprestimosActionPerformed(ActionEvent evt) {
        new GestaoEmprestimos().setVisible(true);
    }

    /**
     * Chama o método ConexaoBD.testarConexao() e mostra o resultado numa caixa JOptionPane.
     */
    private void testarLigacaoBD() {
        if (ConexaoBD.testarConexao()) {
            JOptionPane.showMessageDialog(this, "Ligação à base de dados efetuada com sucesso!");
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível ligar à base de dados.\nVerifique se o MySQL (XAMPP) está ligado e se importou o script_bd.sql.",
                    "Erro de Ligação",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * Método main: ponto de arranque da aplicação ao premir F6 no NetBeans.
     */
    public static void main(String[] args) {
        MenuPrincipal menu = new MenuPrincipal();
        menu.setVisible(true);
    }
}

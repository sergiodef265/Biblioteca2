package view;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Janela vazia do Módulo B (Gestão de Livros) criada na Fase 1 (Tronco Comum).
 * Será implementada pelo Aluno B na branch feature/modulo-b.
 */
public class GestaoLivros extends JFrame {

    public GestaoLivros() {
        setTitle("Gestão de Livros (Módulo B)");
        setSize(450, 220);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Fecha só esta janela
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel lblTexto = new JLabel("Módulo B - Gestão de Livros (a implementar na branch feature/modulo-b)", SwingConstants.CENTER);
        add(lblTexto, BorderLayout.CENTER);

        JPanel painelSul = new JPanel();
        JButton btnFechar = new JButton("Fechar");
        btnFechar.addActionListener(e -> dispose());
        painelSul.add(btnFechar);
        add(painelSul, BorderLayout.SOUTH);
    }
}

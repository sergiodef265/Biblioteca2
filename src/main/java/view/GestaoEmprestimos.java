package view;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Janela vazia do Módulo C (Gestão de Empréstimos) criada na Fase 1 (Tronco Comum).
 * Será implementada pelo Aluno C na branch feature/modulo-c.
 */
public class GestaoEmprestimos extends JFrame {

    public GestaoEmprestimos() {
        setTitle("Gestão de Empréstimos (Módulo C)");
        setSize(450, 220);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Fecha só esta janela
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel lblTexto = new JLabel("Módulo C - Gestão de Empréstimos (a implementar na branch feature/modulo-c)", SwingConstants.CENTER);
        add(lblTexto, BorderLayout.CENTER);

        JPanel painelSul = new JPanel();
        JButton btnFechar = new JButton("Fechar");
        btnFechar.addActionListener(e -> dispose());
        painelSul.add(btnFechar);
        add(painelSul, BorderLayout.SOUTH);
    }
}

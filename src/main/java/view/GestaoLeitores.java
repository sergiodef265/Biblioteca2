package view;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Janela vazia do Módulo A (Gestão de Leitores) criada na Fase 1 (Tronco Comum).
 * Será implementada pelo Aluno A na branch feature/modulo-a.
 */
public class GestaoLeitores extends JFrame {

    public GestaoLeitores() {
        setTitle("Gestão de Leitores (Módulo A)");
        setSize(450, 220);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Fecha só esta janela
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel lblTexto = new JLabel("Módulo A - Gestão de Leitores (a implementar na branch feature/modulo-a)", SwingConstants.CENTER);
        add(lblTexto, BorderLayout.CENTER);

        JPanel painelSul = new JPanel();
        JButton btnFechar = new JButton("Fechar");
        btnFechar.addActionListener(e -> dispose());
        painelSul.add(btnFechar);
        add(painelSul, BorderLayout.SOUTH);
    }
}

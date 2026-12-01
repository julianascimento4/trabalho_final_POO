
    
package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class TelaInicial extends JFrame {

    private JPanel painelPrincipal;

    public TelaInicial() {

        setTitle("Sistema de Doações");
        setSize(866, 608);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBackground(Color.WHITE);

        // Título
        JLabel lblBemVindo = new JLabel("Bem-vindo(a)");
        lblBemVindo.setFont(new Font("Arial", Font.BOLD, 32));
        lblBemVindo.setForeground(Color.BLACK);

        JPanel painelTitulo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelTitulo.setBackground(Color.WHITE);
        painelTitulo.setBorder(
            new EmptyBorder(48, 65, 0, 0)
        );

        painelTitulo.add(lblBemVindo);

        // Painel dos botões
        JPanel painelBotoes = new JPanel(new GridLayout(3, 1, 0, 36));
        painelBotoes.setBackground(Color.WHITE);
        painelBotoes.setBorder(
            new EmptyBorder(55, 50, 90, 50)
        );

        // Botões
        JButton btnDoacao = criarBotao("Fazer doação");
        JButton btnVoluntario = criarBotao("Ser Voluntário");
        JButton btnInstituicoes = criarBotao("Conheça Instituições");

        painelBotoes.add(btnDoacao);
        painelBotoes.add(btnVoluntario);
        painelBotoes.add(btnInstituicoes);

        // Ações dos botões
        btnDoacao.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                "Área de doações");
        });

        btnDoacao.addActionListener(e -> {
            Doacoes tela = new Doacoes();
            tela.setVisible(true);
            this.dispose();
        });

        btnVoluntario.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                "Área de voluntários");
        });

        btnInstituicoes.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                "Área de instituições");
        });

        // Adicionando os painéis
        painelPrincipal.add(painelTitulo, BorderLayout.NORTH);
        painelPrincipal.add(painelBotoes, BorderLayout.CENTER);

        add(painelPrincipal);

    }

    // Método para criar botões arredondados
    private JButton criarBotao(String texto) {

        JButton botao = new JButton(texto) {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());

                g2.fillRoundRect(
                    0, 0, getWidth(), getHeight(),
                    100, 100
                );

                g2.dispose();

                super.paintComponent(g);
            }
        };

        botao.setFont(new Font("Arial", Font.BOLD, 32));
        botao.setBackground(new Color(202, 211, 220));
        botao.setForeground(Color.BLACK);

        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setContentAreaFilled(false);
        botao.setOpaque(false);

        botao.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return botao;
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new TelaInicial().setVisible(true);
        });

    }
}



package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class HistoricoDoacoes extends JFrame {

    private JTable tabela;
    private DefaultTableModel modelo;

    public HistoricoDoacoes() {

        setTitle("Histórico de Doações");
        setSize(866, 608);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBackground(Color.WHITE);

        // Título
        JLabel lblTitulo = new JLabel("Histórico de Doações");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 32));
        lblTitulo.setForeground(Color.BLACK);

        JPanel painelTitulo = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );

        painelTitulo.setBackground(Color.WHITE);
        painelTitulo.setBorder(
            new EmptyBorder(35, 45, 15, 0)
        );

        painelTitulo.add(lblTitulo);

        // Subtítulo
        JLabel lblSubtitulo = new JLabel(
            "Consulte suas doações realizadas."
        );

        lblSubtitulo.setFont(
            new Font("Arial", Font.PLAIN, 16)
        );

        JPanel painelSubtitulo = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );

        painelSubtitulo.setBackground(Color.WHITE);
        painelSubtitulo.add(lblSubtitulo);

        JPanel painelCabecalho = new JPanel(
            new BorderLayout()
        );

        painelCabecalho.setBackground(Color.WHITE);
        painelCabecalho.add(
            painelTitulo, BorderLayout.NORTH
        );

        painelCabecalho.add(
            painelSubtitulo, BorderLayout.CENTER
        );

        // Tabela de doações
        String[] colunas = {
            "Campanha", "Valor", "Data"
        };

        modelo = new DefaultTableModel(colunas, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabela = new JTable(modelo);

        tabela.setFont(new Font("Arial", Font.PLAIN, 15));
        tabela.setRowHeight(40);
        tabela.setSelectionBackground(
            new Color(202, 211, 220)
        );

        tabela.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        tabela.getTableHeader().setBackground(
            new Color(202, 211, 220)
        );

        // Dados de exemplo
        modelo.addRow(new Object[] {
            "Ajude uma família",
            "R$ 100,00",
            "20/11/2026"
        });

        modelo.addRow(new Object[] {
            "Alimentos para todos",
            "R$ 50,00",
            "25/11/2026"
        });

        JScrollPane scroll = new JScrollPane(tabela);

        scroll.setBorder(
            new EmptyBorder(20, 45, 20, 45)
        );

        // Botões
        JPanel painelBotoes = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 25, 15)
        );

        painelBotoes.setBackground(Color.WHITE);

        JButton btnExcluir = criarBotao("Excluir doação");
        JButton btnVoltar = criarBotao("Voltar");

        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnVoltar);

        // Excluir doação selecionada
        btnExcluir.addActionListener(e -> {

            int linha = tabela.getSelectedRow();

            if (linha == -1) {

                JOptionPane.showMessageDialog(
                    this,
                    "Selecione uma doação para excluir!"
                );

            } else {

                int resposta = JOptionPane.showConfirmDialog(
                    this,
                    "Deseja realmente excluir esta doação?",
                    "Confirmar exclusão",
                    JOptionPane.YES_NO_OPTION
                );

                if (resposta == JOptionPane.YES_OPTION) {

                    modelo.removeRow(linha);

                    JOptionPane.showMessageDialog(
                        this,
                        "Doação removida da tabela!"
                    );
                }
            }
        });

        // Voltar
        btnVoltar.addActionListener(e -> {
            dispose();
        });

        // Organização
        painelPrincipal.add(
            painelCabecalho, BorderLayout.NORTH
        );

        painelPrincipal.add(
            scroll, BorderLayout.CENTER
        );

        painelPrincipal.add(
            painelBotoes, BorderLayout.SOUTH
        );

        add(painelPrincipal);
    }

    // Botões arredondados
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

        botao.setFont(
            new Font("Arial", Font.BOLD, 17)
        );

        botao.setBackground(new Color(202, 211, 220));
        botao.setForeground(Color.BLACK);
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setContentAreaFilled(false);
        botao.setOpaque(false);

        botao.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        botao.setPreferredSize(
            new Dimension(190, 45)
        );

        return botao;
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new HistoricoDoacoes().setVisible(true);
        });
    }
}


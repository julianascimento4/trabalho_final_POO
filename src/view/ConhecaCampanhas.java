
package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.time.LocalDate;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

import dao.CampanhaDAO;
import dao.DoacaoDAO;
import dao.DoadorDAO;
import excecoes.ValorInvalidoException;
import model.Campanha;
import model.Doacao;
import model.Doador;
import service.CampanhaService;
import service.DoacaoService;

public class ConhecaCampanhas extends JFrame {

        private final CampanhaService campanhaService = new CampanhaService(new CampanhaDAO());
    private final DoacaoService doacaoService = new DoacaoService(new DoacaoDAO());

    public ConhecaCampanhas() {

        setTitle("");
        setSize(866, 608);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBackground(Color.WHITE);

        // Título
        JLabel lblTitulo = new JLabel("Conheça Campanhas");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 32));
        lblTitulo.setForeground(Color.BLACK);

        JPanel painelTitulo = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );

        painelTitulo.setBackground(Color.WHITE);
        painelTitulo.setBorder(
            new EmptyBorder(30, 45, 10, 0)
        );

        painelTitulo.add(lblTitulo);

        // Subtítulo
        JLabel lblSubtitulo = new JLabel(
        );

        lblSubtitulo.setFont(new Font("Arial", Font.PLAIN, 16));
        lblSubtitulo.setForeground(Color.BLACK);

        JPanel painelSubtitulo = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );

        painelSubtitulo.setBackground(Color.WHITE);
        painelSubtitulo.add(lblSubtitulo);

        JPanel painelCabecalho = new JPanel(
            new BorderLayout()
        );

        painelCabecalho.setBackground(Color.WHITE);
        painelCabecalho.add(painelTitulo, BorderLayout.NORTH);
        painelCabecalho.add(painelSubtitulo, BorderLayout.CENTER);

        // Painel das campanhas
        JPanel painelCampanhas = new JPanel(
            new GridLayout(0, 1, 15, 15)
        );

        painelCampanhas.setBackground(Color.WHITE);
        painelCampanhas.setBorder(
            new EmptyBorder(15, 45, 20, 45)
        );

        ArrayList<Campanha> campanhas = campanhaService.listar();
        for (Campanha c : campanhas) {
            // traz as doações do banco para a campanha calcular o valor arrecadado
            c.setDoacoes(doacaoService.listarPorCampanha(c));
            painelCampanhas.add(criarCampanha(c));
        }

        // Rolagem
        JScrollPane scroll = new JScrollPane(painelCampanhas);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(15);

        // Botão voltar
        JButton btnVoltar = criarBotao("Voltar");

        JPanel painelRodape = new JPanel(
            new FlowLayout(FlowLayout.CENTER)
        );

        painelRodape.setBackground(Color.WHITE);
        painelRodape.add(btnVoltar);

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
            painelRodape, BorderLayout.SOUTH
        );

        add(painelPrincipal);
    }

    // Método para criar cada campanha
    private JPanel criarCampanha(Campanha camp) {

        JPanel painel = new JPanel(new BorderLayout(15, 5));
        painel.setBackground(new Color(202, 211, 220));

        painel.setBorder(
            new EmptyBorder(15, 20, 15, 20)
        );

        // Informações
        JPanel painelInformacoes = new JPanel(
            new GridLayout(3, 1, 0, 5)
        );

        painelInformacoes.setBackground(
            new Color(202, 211, 220)
        );

        JLabel lblNome = new JLabel(camp.getTitulo());
        lblNome.setFont(
            new Font("Arial", Font.BOLD, 20)
        );

        JLabel lblDescricao = new JLabel(camp.getDescricao());
        lblDescricao.setFont(
            new Font("Arial", Font.PLAIN, 14)
        );

        JLabel lblMeta = new JLabel(String.format (
            "Meta: R$ %.2f  |   Arrecadado: R$ %.2f",
            camp.getMetaValor(), camp.getValorArrecadado()));
        lblMeta.setFont(
            new Font("Arial", Font.BOLD, 15)
        );

        painelInformacoes.add(lblNome);
        painelInformacoes.add(lblDescricao);
        painelInformacoes.add(lblMeta);

        // Botão doar
        JButton btnDoar = criarBotao("Escolher e doar");

        btnDoar.addActionListener(e -> {

            String valor = JOptionPane.showInputDialog(
                this,
                "Quanto deseja doar para: " + camp.getTitulo() + "?"
            );

            if (valor == null) {
                return;
            }

            try {
                BigDecimal valorDoacao = new BigDecimal(
                    valor.replace(",", ".")
                );

                if (valorDoacao.compareTo(BigDecimal.ZERO) <= 0) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Digite um valor maior que zero!"
                    );
                    return;
                }

                              Doador doador = new DoadorDAO().buscarPorCpf("12345678901"); // usuário de teste
                if (doador == null) {
                    JOptionPane.showMessageDialog(this, "Doador de teste não encontrado no banco!");
                    return;
                }

                Doacao doacao = new Doacao(doador, camp, LocalDate.now(),
                        "Doação pelo sistema", valorDoacao.doubleValue());

                try {
                    camp.receberDoacao(doacao);   // valida (valor e campanha ativa) e soma
                    if (doacaoService.registrar(doacao)) {   // grava no banco
                        JOptionPane.showMessageDialog(this, "Doação registrada! Obrigado.");
                        dispose();                              // reabre a tela já atualizada
                        new ConhecaCampanhas().setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog(this, "Não foi possível gravar a doação.");
                    }
                } catch (ValorInvalidoException exValor) {
                    JOptionPane.showMessageDialog(this, exValor.getMessage());
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "Digite um valor válido!"
                );
            }
        });

        painel.add(
            painelInformacoes, BorderLayout.CENTER
        );

        painel.add(
            btnDoar, BorderLayout.EAST
        );

        return painel;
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

        botao.setFont(
            new Font("Arial", Font.BOLD, 16)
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
            new Dimension(170, 45)
        );

        return botao;
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new ConhecaCampanhas().setVisible(true);
        });
    }
}


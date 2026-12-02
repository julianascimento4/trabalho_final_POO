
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

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import dao.CampanhaDAO;
import dao.DoacaoDAO;

import excecoes.ValorInvalidoException;

import model.Campanha;
import model.Doacao;
import model.Doador;

import service.CampanhaService;
import service.DoacaoService;

public class ConhecaCampanhas extends JFrame {

    private final CampanhaService campanhaService =
            new CampanhaService(new CampanhaDAO());

    private final DoacaoService doacaoService =
            new DoacaoService(new DoacaoDAO());

    private final Doador doadorLogado;

    public ConhecaCampanhas(Doador doadorLogado) {

        this.doadorLogado = doadorLogado;

        setTitle("Conheça Campanhas");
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
                new FlowLayout(FlowLayout.LEFT));

        painelTitulo.setBackground(Color.WHITE);
        painelTitulo.setBorder(
                new EmptyBorder(30, 45, 10, 0));

        painelTitulo.add(lblTitulo);

        // Subtítulo
        JLabel lblSubtitulo = new JLabel(
                "Escolha uma campanha e contribua!");

        lblSubtitulo.setFont(
                new Font("Arial", Font.PLAIN, 16));

        lblSubtitulo.setForeground(Color.BLACK);

        JPanel painelSubtitulo = new JPanel(
                new FlowLayout(FlowLayout.LEFT));

        painelSubtitulo.setBackground(Color.WHITE);
        painelSubtitulo.add(lblSubtitulo);

        // Cabeçalho
        JPanel painelCabecalho = new JPanel(
                new BorderLayout());

        painelCabecalho.setBackground(Color.WHITE);

        painelCabecalho.add(
                painelTitulo, BorderLayout.NORTH);

        painelCabecalho.add(
                painelSubtitulo, BorderLayout.CENTER);

        // Painel das campanhas
        JPanel painelCampanhas = new JPanel(
                new GridLayout(0, 1, 15, 15));

        painelCampanhas.setBackground(Color.WHITE);

        painelCampanhas.setBorder(
                new EmptyBorder(15, 45, 20, 45));

        // Buscar campanhas no banco
        try {

            ArrayList<Campanha> campanhas =
                    campanhaService.listar();

            if (campanhas == null || campanhas.isEmpty()) {

                JLabel lblVazio = new JLabel(
                        "Nenhuma campanha disponível.",
                        SwingConstants.CENTER);

                lblVazio.setFont(
                        new Font("Arial", Font.PLAIN, 18));

                painelCampanhas.add(lblVazio);

            } else {

                for (Campanha c : campanhas) {

                    // Buscar doações da campanha
                    c.setDoacoes(
                            doacaoService.listarPorCampanha(c));

                    painelCampanhas.add(criarCampanha(c));
                }
            }

        } catch (Exception ex) {

            ex.printStackTrace();

            JLabel lblErro = new JLabel(
                    "Não foi possível carregar as campanhas.",
                    SwingConstants.CENTER);

            lblErro.setFont(
                    new Font("Arial", Font.PLAIN, 18));

            painelCampanhas.add(lblErro);

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar campanhas:\n"
                            + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
        }

        // Rolagem
        JScrollPane scroll = new JScrollPane(painelCampanhas);

        scroll.setBorder(null);

        scroll.getVerticalScrollBar().setUnitIncrement(15);

        // Botão voltar
        JButton btnVoltar = criarBotao("Voltar");

        JPanel painelRodape = new JPanel(
                new FlowLayout(FlowLayout.CENTER));

        painelRodape.setBackground(Color.WHITE);

        painelRodape.add(btnVoltar);

        btnVoltar.addActionListener(e -> {

            dispose();

            new TelaInicial(doadorLogado).setVisible(true);
        });

        // Organização
        painelPrincipal.add(
                painelCabecalho, BorderLayout.NORTH);

        painelPrincipal.add(
                scroll, BorderLayout.CENTER);

        painelPrincipal.add(
                painelRodape, BorderLayout.SOUTH);

        add(painelPrincipal);
    }

    // Criar cada campanha
    private JPanel criarCampanha(Campanha camp) {

        JPanel painel = new JPanel(
                new BorderLayout(15, 5));

        painel.setBackground(new Color(202, 211, 220));

        painel.setBorder(
                new EmptyBorder(15, 20, 15, 20));

        // Informações da campanha
        JPanel painelInformacoes = new JPanel(
                new GridLayout(3, 1, 0, 5));

        painelInformacoes.setBackground(
                new Color(202, 211, 220));

        JLabel lblNome = new JLabel(camp.getTitulo());

        lblNome.setFont(
                new Font("Arial", Font.BOLD, 20));

        JLabel lblDescricao = new JLabel(
                camp.getDescricao());

        lblDescricao.setFont(
                new Font("Arial", Font.PLAIN, 14));

        JLabel lblMeta = new JLabel(String.format(
                "Meta: R$ %.2f  |  Arrecadado: R$ %.2f",
                camp.getMetaValor(),
                camp.getValorArrecadado()));

        lblMeta.setFont(
                new Font("Arial", Font.BOLD, 15));

        painelInformacoes.add(lblNome);
        painelInformacoes.add(lblDescricao);
        painelInformacoes.add(lblMeta);

        // Painel dos botões
        JPanel painelAcoes = new JPanel(
                new GridLayout(2, 1, 0, 10));

        painelAcoes.setBackground(
                new Color(202, 211, 220));

        JButton btnDoar = criarBotao("Escolher e doar");

        JButton btnHistorico = criarBotao(
                "Histórico de Doações");

        // Ação de doar
        btnDoar.addActionListener(e -> {

            String valor = JOptionPane.showInputDialog(
                    this,
                    "Quanto deseja doar para: "
                            + camp.getTitulo() + "?");

            if (valor == null) {
                return;
            }

            try {

                BigDecimal valorDoacao = new BigDecimal(
                        valor.trim().replace(",", "."));

                if (valorDoacao.compareTo(
                        BigDecimal.ZERO) <= 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Digite um valor maior que zero!");

                    return;
                }

                if (doadorLogado == null) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Não foi possível identificar o doador logado!");

                    return;
                }

                Doacao doacao = new Doacao(
                        doadorLogado,
                        camp,
                        LocalDate.now(),
                        "Doação pelo sistema",
                        valorDoacao.doubleValue());

                try {

                    camp.receberDoacao(doacao);

                    if (doacaoService.registrar(doacao)) {

                        JOptionPane.showMessageDialog(
                                this,
                                "Doação registrada! Obrigado.");

                        dispose();

                        new ConhecaCampanhas(doadorLogado)
                                .setVisible(true);

                    } else {

                        JOptionPane.showMessageDialog(
                                this,
                                "Não foi possível gravar a doação.");
                    }

                } catch (ValorInvalidoException exValor) {

                    JOptionPane.showMessageDialog(
                            this,
                            exValor.getMessage());
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Digite um valor válido!");
            }
        });

        // Ação de consultar histórico
        btnHistorico.addActionListener(e -> {

            HistoricoDoacoes tela = new HistoricoDoacoes(
                    camp.getIdCampanha());

            tela.setVisible(true);
        });

        painelAcoes.add(btnDoar);
        painelAcoes.add(btnHistorico);

        painel.add(
                painelInformacoes,
                BorderLayout.CENTER);

        painel.add(
                painelAcoes,
                BorderLayout.EAST);

        return painel;
    }

    // Criar botões arredondados
    private JButton criarBotao(String texto) {

        JButton botao = new JButton(texto) {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(getBackground());

                g2.fillRoundRect(
                        0, 0, getWidth(), getHeight(),
                        100, 100);

                g2.dispose();

                super.paintComponent(g);
            }
        };

        botao.setFont(
                new Font("Arial", Font.BOLD, 15));

        botao.setBackground(
                new Color(202, 211, 220));

        botao.setForeground(Color.BLACK);

        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setContentAreaFilled(false);
        botao.setOpaque(false);

        botao.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        botao.setPreferredSize(
                new Dimension(190, 45));

        return botao;
    }
}


package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Dimension;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JButton;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import dao.HistoricoDoacoesDAO;
import model.Doacao;

public class HistoricoDoacoes extends JFrame {

    private JTable tabela;
    private DefaultTableModel modelo;

    private HistoricoDoacoesDAO dao;

    private String idCampanha;

    public HistoricoDoacoes(String idCampanha) {

        this.idCampanha = idCampanha;
        this.dao = new HistoricoDoacoesDAO();

        setTitle("Histórico de Doações");
        setSize(866, 608);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painelPrincipal = new JPanel(
                new BorderLayout());

        painelPrincipal.setBackground(Color.WHITE);

        // Título
        JLabel lblTitulo = new JLabel(
                "Histórico de Doações");

        lblTitulo.setFont(
                new Font("Arial", Font.BOLD, 32));

        lblTitulo.setForeground(Color.BLACK);

        JPanel painelTitulo = new JPanel(
                new FlowLayout(FlowLayout.LEFT));

        painelTitulo.setBackground(Color.WHITE);

        painelTitulo.setBorder(
                new EmptyBorder(35, 45, 15, 0));

        painelTitulo.add(lblTitulo);

        // Subtítulo
        JLabel lblSubtitulo = new JLabel(
                "Confira todas as contribuições recebidas pela campanha.");

        lblSubtitulo.setFont(
                new Font("Arial", Font.PLAIN, 16));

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

        // Tabela
        String[] colunas = {
                "Doador",
                "Valor",
                "Data",
                "Descrição"
        };

        modelo = new DefaultTableModel(colunas, 0) {

            @Override
            public boolean isCellEditable(
                    int row, int column) {

                return false;
            }
        };

        tabela = new JTable(modelo);

        tabela.setFont(
                new Font("Arial", Font.PLAIN, 14));

        tabela.setRowHeight(40);

        tabela.setSelectionBackground(
                new Color(202, 211, 220));

        tabela.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 15));

        tabela.getTableHeader().setBackground(
                new Color(202, 211, 220));

        // Rolagem da tabela
        JScrollPane scroll = new JScrollPane(tabela);

        scroll.setBorder(
                new EmptyBorder(20, 45, 20, 45));

        // Botão voltar
        JButton btnVoltar = new JButton("Voltar");

        btnVoltar.setFont(
                new Font("Arial", Font.BOLD, 17));

        btnVoltar.setBackground(
                new Color(202, 211, 220));

        btnVoltar.setForeground(Color.BLACK);

        btnVoltar.setFocusPainted(false);

        btnVoltar.setPreferredSize(
                new Dimension(190, 45));

        JPanel painelBotoes = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 25, 15));

        painelBotoes.setBackground(Color.WHITE);

        painelBotoes.add(btnVoltar);

        btnVoltar.addActionListener(e -> dispose());

        // Organização da tela
        painelPrincipal.add(
                painelCabecalho,
                BorderLayout.NORTH);

        painelPrincipal.add(
                scroll,
                BorderLayout.CENTER);

        painelPrincipal.add(
                painelBotoes,
                BorderLayout.SOUTH);

        add(painelPrincipal);

        // Carregar doações
        carregarDoacoes();
    }

    // Buscar e exibir as doações da campanha
    private void carregarDoacoes() {

        modelo.setRowCount(0);

        ArrayList<Doacao> lista =
                dao.listarPorCampanha(idCampanha);

        NumberFormat formatoMoeda =
                NumberFormat.getCurrencyInstance(
                        new Locale("pt", "BR"));

        DateTimeFormatter formatoData =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        for (Doacao d : lista) {

            modelo.addRow(new Object[] {

                    d.getDoador().getNome(),

                    formatoMoeda.format(d.getValor()),

                    d.getData().format(formatoData),

                    d.getDescricao()
            });
        }

        if (lista.isEmpty()) {

            JLabel aviso = new JLabel(
                    "Esta campanha ainda não recebeu doações.");

            aviso.setFont(
                    new Font("Arial", Font.PLAIN, 16));

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    aviso,
                    "Histórico de Doações",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Teste da tela
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Substitua pelo ID de uma campanha existente
            new HistoricoDoacoes("CAMP001")
                    .setVisible(true);

        });
    }
}

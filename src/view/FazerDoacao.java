
package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class FazerDoacao extends JFrame {

    private JTextField txtTipo;
    private JTextField txtData;
    private JTextField txtInstituicao;

    private Doacoes doacoes;

    public FazerDoacao(Doacoes doacoes) {

        this.doacoes = doacoes;

        setTitle("Fazer doação");
        setSize(880, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(null);
        painel.setBackground(Color.WHITE);

        painel.setBorder(
            new LineBorder(new Color(145, 70, 255), 2)
        );

        // Título
        JLabel titulo = new JLabel("Fazer doação", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 32));
        titulo.setBounds(0, 55, 860, 55);
        painel.add(titulo);

        // Tipo
        JLabel lblTipo = new JLabel("Tipo:");
        lblTipo.setFont(new Font("Arial", Font.BOLD, 32));
        lblTipo.setBounds(80, 130, 100, 50);
        painel.add(lblTipo);

        txtTipo = criarCampo();
        txtTipo.setBounds(173, 125, 336, 63);
        painel.add(txtTipo);

        // Data
        JLabel lblData = new JLabel("Data:");
        lblData.setFont(new Font("Arial", Font.BOLD, 32));
        lblData.setBounds(80, 240, 110, 50);
        painel.add(lblData);

        txtData = criarCampo();
        txtData.setBounds(183, 235, 336, 63);
        painel.add(txtData);

        // Instituição
        JLabel lblInstituicao = new JLabel("Instituição:");
        lblInstituicao.setFont(new Font("Arial", Font.BOLD, 32));
        lblInstituicao.setBounds(75, 350, 200, 50);
        painel.add(lblInstituicao);

        txtInstituicao = criarCampo();
        txtInstituicao.setBounds(268, 345, 336, 63);
        painel.add(txtInstituicao);

        // Botão Cadastrar
        JButton btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.setFont(new Font("Arial", Font.BOLD, 32));
        btnCadastrar.setBounds(300, 520, 260, 55);
        btnCadastrar.setBorderPainted(false);
        btnCadastrar.setFocusPainted(false);
        btnCadastrar.setContentAreaFilled(false);
        btnCadastrar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        painel.add(btnCadastrar);

        btnCadastrar.addActionListener(e -> cadastrar());

        // Retornar à tela principal ao fechar
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                doacoes.setVisible(true);
            }
        });

        setContentPane(painel);
    }

    // Criar campos de texto
    private JTextField criarCampo() {

        JTextField campo = new JTextField();

        campo.setFont(new Font("Arial", Font.PLAIN, 15));
        campo.setHorizontalAlignment(JTextField.CENTER);
        campo.setBackground(new Color(203, 212, 221));
        campo.setBorder(
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        );

        return campo;
    }

    // Cadastrar doação
    private void cadastrar() {

        String tipo = txtTipo.getText().trim();
        String data = txtData.getText().trim();
        String instituicao = txtInstituicao.getText().trim();

        if (tipo.isEmpty() || data.isEmpty() || instituicao.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Preencha todos os campos!",
                "Atenção",
                JOptionPane.WARNING_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Doação cadastrada com sucesso!"
            );

            txtTipo.setText("");
            txtData.setText("");
            txtInstituicao.setText("");

            dispose();
        }
    }
}

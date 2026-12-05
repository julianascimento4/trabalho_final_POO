package view;

import java.awt.EventQueue;
import java.awt.Color;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Insets;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import dao.DoadorDAO;
import model.Doador;

public class TelaCadastro extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JTextField txtUsuario;
    private JPasswordField passwordField;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {

        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    TelaCadastro frame = new TelaCadastro();
                    frame.setVisible(true);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public TelaCadastro() {

        setTitle("");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(860, 610);
        setLocationRelativeTo(null);

        // Painel principal
        contentPane = new JPanel();
        contentPane.setBackground(Color.WHITE);
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(new GridBagLayout());

        setContentPane(contentPane);

        // Painel central
        JPanel painelCentral = new JPanel();
        painelCentral.setBackground(Color.WHITE);
        painelCentral.setLayout(new GridBagLayout());

        // Título
        JLabel lblTitulo = new JLabel("CPF");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 34));

        GridBagConstraints gbcTitulo = new GridBagConstraints();

        gbcTitulo.gridx = 0;
        gbcTitulo.gridy = 0;
        gbcTitulo.gridwidth = 2;
        gbcTitulo.insets = new Insets(0, 0, 60, 0);
        gbcTitulo.anchor = GridBagConstraints.CENTER;

        painelCentral.add(lblTitulo, gbcTitulo);

        // Label usuário
        JLabel lblUsuario = new JLabel("CPF");
        lblUsuario.setFont(new Font("Arial", Font.BOLD, 20));

        GridBagConstraints gbcUsuario = new GridBagConstraints();

        gbcUsuario.gridx = 0;
        gbcUsuario.gridy = 1;
        gbcUsuario.insets = new Insets(10, 0, 10, 10);
        gbcUsuario.anchor = GridBagConstraints.EAST;

        painelCentral.add(lblUsuario, gbcUsuario);

        // Campo usuário
        txtUsuario = new JTextField(20);
        txtUsuario.setFont(new Font("Arial", Font.PLAIN, 18));
        txtUsuario.setBackground(new Color(205, 214, 222));

        GridBagConstraints gbcCampoUsuario = new GridBagConstraints();

        gbcCampoUsuario.gridx = 1;
        gbcCampoUsuario.gridy = 1;
        gbcCampoUsuario.insets = new Insets(10, 0, 10, 0);
        gbcCampoUsuario.fill = GridBagConstraints.HORIZONTAL;

        painelCentral.add(txtUsuario, gbcCampoUsuario);

        // Label senha
        JLabel lblSenha = new JLabel("Senha");
        lblSenha.setFont(new Font("Arial", Font.BOLD, 20));

        GridBagConstraints gbcSenha = new GridBagConstraints();

        gbcSenha.gridx = 0;
        gbcSenha.gridy = 2;
        gbcSenha.insets = new Insets(10, 0, 10, 10);
        gbcSenha.anchor = GridBagConstraints.EAST;

        painelCentral.add(lblSenha, gbcSenha);

        // Campo senha
        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 18));
        passwordField.setBackground(new Color(205, 214, 222));

        GridBagConstraints gbcCampoSenha = new GridBagConstraints();

        gbcCampoSenha.gridx = 1;
        gbcCampoSenha.gridy = 2;
        gbcCampoSenha.insets = new Insets(10, 0, 10, 0);
        gbcCampoSenha.fill = GridBagConstraints.HORIZONTAL;

        painelCentral.add(passwordField, gbcCampoSenha);

        // Painel dos botões
        JPanel painelBotoes = new JPanel();

        painelBotoes.setBackground(Color.WHITE);
        painelBotoes.setLayout(
            new FlowLayout(FlowLayout.CENTER, 20, 20)
        );

        // Botão entrar
        JButton btnEntrar = new JButton("ENTRAR");
        btnEntrar.setFont(new Font("Arial", Font.BOLD, 18));

        // Botão registrar
        JButton btnRegistrar = new JButton("REGISTRAR");
        btnRegistrar.setFont(new Font("Arial", Font.BOLD, 18));

        // Evento do botão entrar
        btnEntrar.addActionListener(e -> {

            String cpf = txtUsuario.getText().replaceAll("\\D", "");
            String senha = new String(passwordField.getPassword());

            if (cpf.isEmpty() || senha.isEmpty()) {
                JOptionPane.showMessageDialog(
                    TelaCadastro.this,
                    "Preencha o CPF e a senha!"
                );
                return;
            }

            DoadorDAO dao = new DoadorDAO();

            Doador doador = dao.buscarPorCpf(cpf);

            System.out.println("Doador encontrado? " + (doador != null));

            if (doador != null) {
                boolean senhaCorreta = doador.getSenha().equals(senha);

                System.out.println("Senha corresponde? " + senhaCorreta);

                if (senhaCorreta) {
                    JOptionPane.showMessageDialog(
                        TelaCadastro.this,
                        "Login realizado com sucesso!"
                    );

                    TelaInicial tela = new TelaInicial(doador);
                    tela.setVisible(true);
                    TelaCadastro.this.dispose();

                } else {
                    JOptionPane.showMessageDialog(
                        TelaCadastro.this,
                        "Senha incorreta!"
                    );
                }

            } else {
                JOptionPane.showMessageDialog(
                    TelaCadastro.this,
                    "CPF não encontrado!"
                );
            }
        });
        painelBotoes.add(btnEntrar);
        painelBotoes.add(btnRegistrar);

        // Posicionamento do painel dos botões
        GridBagConstraints gbcBotoes = new GridBagConstraints();

        gbcBotoes.gridx = 0;
        gbcBotoes.gridy = 3;
        gbcBotoes.gridwidth = 2;
        gbcBotoes.insets = new Insets(35, 0, 0, 0);
        gbcBotoes.anchor = GridBagConstraints.CENTER;

        painelCentral.add(painelBotoes, gbcBotoes);

        // Adiciona o painel central ao frame
        contentPane.add(painelCentral);
    }
}


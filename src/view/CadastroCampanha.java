
package view;

import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import dao.CampanhaDAO;
import dao.InstituicaoDAO;

import model.Campanha;
import model.Doador;
import model.Instituicao;

import service.CampanhaService;
import service.InstituicaoService;

public class CadastroCampanha extends JFrame {

    private final Doador doadorLogado;

    public CadastroCampanha(Doador doadorLogado) {

        this.doadorLogado = doadorLogado;

        setTitle("Cadastrar Campanha");
        setSize(866, 608);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBackground(Color.WHITE);

        // Título
        JLabel lblTitulo = new JLabel("Cadastrar Campanha");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 32));
        lblTitulo.setForeground(Color.BLACK);

        JPanel painelTitulo = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );

        painelTitulo.setBackground(Color.WHITE);
        painelTitulo.setBorder(
            new EmptyBorder(35, 65, 15, 0)
        );

        painelTitulo.add(lblTitulo);

        // Painel do formulário
        JPanel painelFormulario = new JPanel(
            new GridLayout(8, 1, 10, 8)
        );

        painelFormulario.setBackground(Color.WHITE);
        painelFormulario.setBorder(
            new EmptyBorder(15, 100, 35, 100)
        );

        // Campos
        JLabel lblNome = criarLabel("Nome da campanha:");
        JTextField txtNome = new JTextField();

        JLabel lblDescricao = criarLabel("Descrição:");
        JTextArea txtDescricao = new JTextArea();

        txtDescricao.setFont(
            new Font("Arial", Font.PLAIN, 16)
        );

        txtDescricao.setLineWrap(true);
        txtDescricao.setWrapStyleWord(true);

        JScrollPane scrollDescricao = new JScrollPane(
            txtDescricao
        );

        JLabel lblMeta = criarLabel("Meta de arrecadação:");
        JTextField txtMeta = new JTextField();

        JLabel lblData = criarLabel(
            "Data de início (dd/mm/aaaa):"
        );

        JTextField txtData = new JTextField();

        // Adicionando campos
        painelFormulario.add(lblNome);
        painelFormulario.add(txtNome);

        painelFormulario.add(lblDescricao);
        painelFormulario.add(scrollDescricao);

        painelFormulario.add(lblMeta);
        painelFormulario.add(txtMeta);

        painelFormulario.add(lblData);
        painelFormulario.add(txtData);

        // Painel dos botões
        JPanel painelBotoes = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 30, 10)
        );

        painelBotoes.setBackground(Color.WHITE);

        JButton btnCadastrar = criarBotao("Cadastrar");
        JButton btnVoltar = criarBotao("Voltar");

        painelBotoes.add(btnCadastrar);
        painelBotoes.add(btnVoltar);

        // Ação do botão Cadastrar
        btnCadastrar.addActionListener(e -> {

            if (txtNome.getText().trim().isEmpty()
                || txtDescricao.getText().trim().isEmpty()
                || txtMeta.getText().trim().isEmpty()
                || txtData.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Preencha todos os campos!"
                );

                return;
            }

            try {

                double meta = Double.parseDouble(
                    txtMeta.getText().trim().replace(",", ".")
                );

                if (meta <= 0) {

                    JOptionPane.showMessageDialog(
                        this,
                        "A meta deve ser maior que zero!"
                    );

                    return;
                }

                LocalDate data = LocalDate.parse(
                    txtData.getText().trim(),
                    DateTimeFormatter.ofPattern("dd/MM/yyyy")
                );

                // Buscar instituição de teste
                Instituicao inst = new InstituicaoService(
                    new InstituicaoDAO()
                ).buscarPorCnpj("12345678000199");

                if (inst == null) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Instituição de teste não encontrada no banco!"
                    );

                    return;
                }

                // Criar campanha
                Campanha nova = new Campanha(
                    "C" + System.currentTimeMillis(),
                    txtNome.getText().trim(),
                    txtDescricao.getText().trim(),
                    data,
                    inst,
                    meta
                );

                // Salvar no banco
                if (new CampanhaService(
                        new CampanhaDAO()
                    ).cadastrar(nova)) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Campanha cadastrada com sucesso!"
                    );

                    txtNome.setText("");
                    txtDescricao.setText("");
                    txtMeta.setText("");
                    txtData.setText("");

                } else {

                    JOptionPane.showMessageDialog(
                        this,
                        "Não foi possível gravar a campanha."
                    );
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "Digite uma meta válida!"
                );

            } catch (DateTimeParseException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "Use a data no formato dd/mm/aaaa!"
                );
            }
        });

        // Ação do botão Voltar
        btnVoltar.addActionListener(e -> {

            new TelaInicial(doadorLogado).setVisible(true);
            dispose();

        });

        // Organização da tela
        painelPrincipal.add(
            painelTitulo,
            BorderLayout.NORTH
        );

        painelPrincipal.add(
            painelFormulario,
            BorderLayout.CENTER
        );

        painelPrincipal.add(
            painelBotoes,
            BorderLayout.SOUTH
        );

        add(painelPrincipal);
    }

    // Método para criar labels
    private JLabel criarLabel(String texto) {

        JLabel label = new JLabel(texto);

        label.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        label.setForeground(Color.BLACK);

        return label;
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
            new Font("Arial", Font.BOLD, 18)
        );

        botao.setBackground(
            new Color(202, 211, 220)
        );

        botao.setForeground(Color.BLACK);
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setContentAreaFilled(false);
        botao.setOpaque(false);

        botao.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        botao.setPreferredSize(
            new Dimension(200, 50)
        );

        return botao;
    }
}

package view;

import java.awt.*;
import javax.swing.*;

public class Doacoes extends JFrame {

    public Doacoes() {

        setTitle("Doações");
        setSize(850, 610);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(null);
        painel.setBackground(Color.WHITE);

        // Título
        JLabel titulo = new JLabel("Doações");
        titulo.setFont(new Font("Arial", Font.BOLD, 56));
        titulo.setBounds(300, 40, 250, 80);
        painel.add(titulo);

        // Histórico
        JLabel historico = new JLabel("Histórico de doações");
        historico.setFont(new Font("Arial", Font.BOLD, 20));
        historico.setBounds(40, 115, 300, 30);
        painel.add(historico);

        // Colunas
        JLabel tipo = new JLabel("Tipo");
        tipo.setFont(new Font("Arial", Font.BOLD, 20));
        tipo.setBounds(130, 170, 100, 30);
        painel.add(tipo);

        JLabel data = new JLabel("Data");
        data.setFont(new Font("Arial", Font.BOLD, 20));
        data.setBounds(405, 170, 100, 30);
        painel.add(data);

        JLabel instituicao = new JLabel("Instituição");
        instituicao.setFont(new Font("Arial", Font.BOLD, 20));
        instituicao.setBounds(620, 170, 150, 30);
        painel.add(instituicao);

        // Botão Cadastrar
        JButton cadastrar = new JButton("Cadastrar");
        cadastrar.setFont(new Font("Arial", Font.BOLD, 18));
        cadastrar.setBounds(540, 510, 150, 45);
        painel.add(cadastrar);

        // Botão Excluir
        JButton excluir = new JButton("Excluir");
        excluir.setFont(new Font("Arial", Font.BOLD, 18));
        excluir.setBounds(690, 510, 140, 45);
        painel.add(excluir);

        // Ação do botão Cadastrar
        cadastrar.addActionListener(e -> {
            setVisible(false);

            FazerDoacao telaCadastro = new FazerDoacao(this);
            telaCadastro.setVisible(true);
        });

        // Ação do botão Excluir
        excluir.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                this,
                "Selecione uma doação para excluir."
            );
        });

        setContentPane(painel);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            Doacoes tela = new Doacoes();
            tela.setVisible(true);
        });
    }
}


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
        JLabel historico = new JLabel("Historico de doações");
        historico.setFont(new Font("Arial", Font.BOLD, 20));
        historico.setBounds(40, 115, 300, 30);
        painel.add(historico);

        // Colunas
        JLabel tipo = new JLabel("tipo");
        tipo.setFont(new Font("Arial", Font.BOLD, 20));
        tipo.setBounds(130, 170, 100, 30);
        painel.add(tipo);

        JLabel data = new JLabel("data");
        data.setFont(new Font("Arial", Font.BOLD, 20));
        data.setBounds(405, 170, 100, 30);
        painel.add(data);

        JLabel instituicao = new JLabel("instituicao");
        instituicao.setFont(new Font("Arial", Font.BOLD, 20));
        instituicao.setBounds(620, 170, 150, 30);
        painel.add(instituicao);

        // Botões
        JButton cadastrar = new JButton("cadastrar " + " doação");
        cadastrar.setFont(new Font("Arial", Font.BOLD, 18));
        cadastrar.setBounds(540, 510, 150, 45);
        painel.add(cadastrar);

        JButton excluir = new JButton("excluir " +  " doação");
        excluir.setFont(new Font("Arial", Font.BOLD, 18));
        excluir.setBounds(690, 510, 140, 45);
        painel.add(excluir);

        add(painel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Doacoes();
    }
}


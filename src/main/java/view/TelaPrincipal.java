package view;

import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    private JButton botaoNinjas;
    private JButton botaoMissoes;
    private JButton botaoVincular;
    private JButton botaoTotalizadores;
    private JButton botaoViews;
    private JButton botaoSair;

    public TelaPrincipal() {

        setTitle("Sistema de Gerenciamento Ninja");
        setSize(500, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 20));

        painelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(20, 40, 20, 40)
        );

        JLabel titulo = new JLabel(
                "SISTEMA DE GERENCIAMENTO NINJA",
                SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 22));

        painelPrincipal.add(titulo, BorderLayout.NORTH);

        JPanel painelBotoes = new JPanel(new GridLayout(6, 1, 10, 10));

        botaoNinjas = new JButton("Cadastro de Ninjas");
        botaoMissoes = new JButton("Cadastro de Missões");
        botaoVincular = new JButton("Vincular Ninja a Missão");
        botaoTotalizadores = new JButton("Totalizadores");
        botaoViews = new JButton("Consulta das Views");
        botaoSair = new JButton("Sair");

        painelBotoes.add(botaoNinjas);
        painelBotoes.add(botaoMissoes);
        painelBotoes.add(botaoVincular);
        painelBotoes.add(botaoTotalizadores);
        painelBotoes.add(botaoViews);
        painelBotoes.add(botaoSair);

        painelPrincipal.add(painelBotoes, BorderLayout.CENTER);

        add(painelPrincipal);

        botaoNinjas.addActionListener(e -> new TelaNinja().setVisible(true));

        botaoMissoes.addActionListener(e -> new TelaMissao().setVisible(true));

        botaoVincular.addActionListener(
                e -> new TelaVincularMissao().setVisible(true));

        botaoTotalizadores.addActionListener(
                e -> new TelaTotalizadores().setVisible(true));

        botaoViews.addActionListener(
                e -> new TelaConsultaViews().setVisible(true));

        botaoSair.addActionListener(e -> System.exit(0));
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            TelaPrincipal tela = new TelaPrincipal();
            tela.setVisible(true);
        });
    }
}
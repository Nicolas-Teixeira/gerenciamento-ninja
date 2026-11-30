
package view;

import javax.swing.*;
import java.awt.*;

public class TelaNinja extends JFrame {

    private JTextField campoNome;
    private JTextField campoVila;
    private JTextField campoCla;
    private JTextField campoChakra;

    private JComboBox<String> comboRank;
    private JComboBox<String> comboStatus;

    public TelaNinja() {

        setTitle("Sistema de Gerenciamento Ninja");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel titulo = new JLabel(
                "GERENCIAMENTO DE NINJAS",
                SwingConstants.CENTER
        );
        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        painelPrincipal.add(titulo, BorderLayout.NORTH);

        // Painel dos campos
        JPanel painelCampos = new JPanel(new GridLayout(6, 2, 10, 10));

        campoNome = new JTextField();
        campoVila = new JTextField();
        campoCla = new JTextField();
        campoChakra = new JTextField();

        comboRank = new JComboBox<>(
                new String[]{"Genin", "Chunin", "Jounin", "Kage"}
        );

        comboStatus = new JComboBox<>(
                new String[]{"Ativo", "Inativo"}
        );

        painelCampos.add(new JLabel("Nome:"));
        painelCampos.add(campoNome);

        painelCampos.add(new JLabel("Vila:"));
        painelCampos.add(campoVila);

        painelCampos.add(new JLabel("Clã:"));
        painelCampos.add(campoCla);

        painelCampos.add(new JLabel("Rank:"));
        painelCampos.add(comboRank);

        painelCampos.add(new JLabel("Natureza do Chakra:"));
        painelCampos.add(campoChakra);

        painelCampos.add(new JLabel("Status:"));
        painelCampos.add(comboStatus);

        painelPrincipal.add(painelCampos, BorderLayout.CENTER);

        add(painelPrincipal);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            TelaNinja tela = new TelaNinja();
            tela.setVisible(true);
        });
    }
}

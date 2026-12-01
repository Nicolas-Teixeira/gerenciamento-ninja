package view;

import model.ResultadoConsulta;
import service.ConsultaViewService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;

public class TelaConsultaViews extends JFrame {

    private JComboBox<String> comboViews;
    private JButton botaoConsultar;

    private JTable tabelaResultado;
    private DefaultTableModel modeloTabela;

    private ConsultaViewService consultaViewService;

    public TelaConsultaViews() {

        consultaViewService = new ConsultaViewService();

        setTitle("Sistema de Gerenciamento Ninja - Consulta das Views");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));

        painelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel titulo = new JLabel(
                "CONSULTA DAS VIEWS",
                SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        painelPrincipal.add(titulo, BorderLayout.NORTH);

        JPanel painelCampos = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        comboViews = new JComboBox<>(
                consultaViewService.listarViews().toArray(new String[0])
        );

        botaoConsultar = new JButton("Consultar");

        painelCampos.add(new JLabel("View:"));
        painelCampos.add(comboViews);
        painelCampos.add(botaoConsultar);

        modeloTabela = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaResultado = new JTable(modeloTabela);

        JScrollPane rolagem = new JScrollPane(tabelaResultado);

        JPanel painelCentro = new JPanel(new BorderLayout(10, 10));

        painelCentro.add(painelCampos, BorderLayout.NORTH);
        painelCentro.add(rolagem, BorderLayout.CENTER);

        painelPrincipal.add(painelCentro, BorderLayout.CENTER);

        add(painelPrincipal);

        botaoConsultar.addActionListener(e -> consultar());
        comboViews.addActionListener(e -> consultar());

        consultar();
    }

    private void consultar() {

        String rotulo = (String) comboViews.getSelectedItem();

        try {

            ResultadoConsulta resultado = consultaViewService.consultar(rotulo);

            modeloTabela.setRowCount(0);
            modeloTabela.setColumnIdentifiers(resultado.getColunas().toArray());

            for (Object[] linha : resultado.getLinhas()) {
                modeloTabela.addRow(linha);
            }

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Dados inválidos",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao consultar view: " + e.getMessage(),
                    "Erro no banco de dados",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            TelaConsultaViews tela = new TelaConsultaViews();
            tela.setVisible(true);
        });
    }
}
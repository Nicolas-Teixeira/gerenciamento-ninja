package view;

import model.Totalizador;
import service.TotalizadorService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TelaTotalizadores extends JFrame {

    private JButton botaoGerar;
    private JButton botaoHistorico;

    private JLabel rotuloInfo;

    private JTable tabelaTotalizadores;
    private DefaultTableModel modeloTabela;

    private TotalizadorService totalizadorService;

    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public TelaTotalizadores() {

        totalizadorService = new TotalizadorService();

        setTitle("Sistema de Gerenciamento Ninja - Totalizadores");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));

        painelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel titulo = new JLabel(
                "TOTALIZADORES",
                SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        painelPrincipal.add(titulo, BorderLayout.NORTH);

        modeloTabela = new DefaultTableModel(
                new Object[]{"Descrição", "Quantidade", "Data de Geração"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaTotalizadores = new JTable(modeloTabela);

        JScrollPane rolagem = new JScrollPane(tabelaTotalizadores);

        JPanel painelCentro = new JPanel(new BorderLayout(10, 10));

        rotuloInfo = new JLabel(
                "Clique em \"Gerar e Salvar\" para calcular os totalizadores.",
                SwingConstants.CENTER
        );

        painelCentro.add(rotuloInfo, BorderLayout.NORTH);
        painelCentro.add(rolagem, BorderLayout.CENTER);

        painelPrincipal.add(painelCentro, BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel(new FlowLayout());

        botaoGerar = new JButton("Gerar e Salvar Totalizadores");
        botaoHistorico = new JButton("Ver Histórico Salvo");

        painelBotoes.add(botaoGerar);
        painelBotoes.add(botaoHistorico);

        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);

        add(painelPrincipal);

        botaoGerar.addActionListener(e -> gerarTotalizadores());
        botaoHistorico.addActionListener(e -> carregarHistorico());
    }

    private void gerarTotalizadores() {

        try {

            List<Totalizador> lista = totalizadorService.gerarESalvar();

            preencherTabela(lista);

            rotuloInfo.setText(
                    lista.size() + " totalizadores gerados e salvos em tb_totalizador_ninja.");

            JOptionPane.showMessageDialog(
                    this,
                    "Totalizadores gerados e salvos com sucesso!"
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao gerar totalizadores: " + e.getMessage(),
                    "Erro no banco de dados",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }


    private void carregarHistorico() {

        try {

            List<Totalizador> lista = totalizadorService.listarHistorico();

            preencherTabela(lista);

            rotuloInfo.setText(
                    "Histórico salvo: " + lista.size() + " registros.");

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar histórico: " + e.getMessage(),
                    "Erro no banco de dados",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    private void preencherTabela(List<Totalizador> lista) {

        modeloTabela.setRowCount(0);

        for (Totalizador t : lista) {

            modeloTabela.addRow(new Object[]{
                    t.getDescricao(),
                    t.getQuantidade(),
                    t.getDataGeracao().format(FORMATO)
            });
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            TelaTotalizadores tela = new TelaTotalizadores();
            tela.setVisible(true);
        });
    }
}
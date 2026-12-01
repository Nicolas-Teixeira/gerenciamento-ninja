
package view;

import model.Ninja;
import service.NinjaService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class TelaNinja extends JFrame {

    private JTextField campoNome;
    private JTextField campoVila;
    private JTextField campoCla;
    private JTextField campoChakra;

    private JComboBox<String> comboRank;
    private JComboBox<String> comboStatus;

    private JButton botaoCadastrar;
    private JButton botaoAtualizar;
    private JButton botaoExcluir;
    private JButton botaoLimpar;

    private JTable tabelaNinjas;
    private DefaultTableModel modeloTabela;

    private NinjaService ninjaService;

    private int idNinjaSelecionado = -1;

    public TelaNinja() {

        ninjaService = new NinjaService();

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

        // Campos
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

        // Tabela
        JPanel painelCentro = new JPanel(new BorderLayout(10, 15));

        painelCentro.add(painelCampos, BorderLayout.NORTH);

        modeloTabela = new DefaultTableModel(
                new Object[]{
                        "ID", "Nome", "Vila", "Clã",
                        "Rank", "Chakra", "Status"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaNinjas = new JTable(modeloTabela);

        tabelaNinjas.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tabelaNinjas.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                carregarNinjaSelecionado();
            }
        });

        JScrollPane rolagem = new JScrollPane(tabelaNinjas);

        painelCentro.add(rolagem, BorderLayout.CENTER);

        painelPrincipal.add(painelCentro, BorderLayout.CENTER);

        // Botões
        JPanel painelBotoes = new JPanel(new FlowLayout());

        botaoCadastrar = new JButton("Cadastrar");
        botaoAtualizar = new JButton("Atualizar");
        botaoExcluir = new JButton("Excluir");
        botaoLimpar = new JButton("Limpar");

        painelBotoes.add(botaoCadastrar);
        painelBotoes.add(botaoAtualizar);
        painelBotoes.add(botaoExcluir);
        painelBotoes.add(botaoLimpar);

        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);

        add(painelPrincipal);

        // Ações dos botões
        botaoCadastrar.addActionListener(e -> cadastrarNinja());
        botaoAtualizar.addActionListener(e -> atualizarNinja());
        botaoExcluir.addActionListener(e -> excluirNinja());
        botaoLimpar.addActionListener(e -> limparCampos());

        carregarNinjas();
    }

    // Carregar ninjas na tabela
    private void carregarNinjas() {

        modeloTabela.setRowCount(0);

        try {

            List<Ninja> ninjas = ninjaService.listarTodos();

            for (Ninja ninja : ninjas) {

                modeloTabela.addRow(new Object[]{
                        ninja.getId(),
                        ninja.getNome(),
                        ninja.getVila(),
                        ninja.getCla(),
                        ninja.getRankNinja(),
                        ninja.getNaturezaChakra(),
                        ninja.getStatus()
                });
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar os ninjas: " + e.getMessage(),
                    "Erro no banco de dados",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    // Carregar dados do ninja selecionado
    private void carregarNinjaSelecionado() {

        int linha = tabelaNinjas.getSelectedRow();

        if (linha >= 0) {

            idNinjaSelecionado = (int) modeloTabela.getValueAt(linha, 0);

            campoNome.setText(
                    modeloTabela.getValueAt(linha, 1).toString()
            );

            campoVila.setText(
                    modeloTabela.getValueAt(linha, 2).toString()
            );

            campoCla.setText(
                    modeloTabela.getValueAt(linha, 3).toString()
            );

            comboRank.setSelectedItem(
                    modeloTabela.getValueAt(linha, 4).toString()
            );

            campoChakra.setText(
                    modeloTabela.getValueAt(linha, 5).toString()
            );

            comboStatus.setSelectedItem(
                    modeloTabela.getValueAt(linha, 6).toString()
            );
        }
    }

    // Cadastrar ninja
    private void cadastrarNinja() {

        try {

            Ninja ninja = new Ninja(
                    campoNome.getText().trim(),
                    campoVila.getText().trim(),
                    campoCla.getText().trim(),
                    (String) comboRank.getSelectedItem(),
                    campoChakra.getText().trim(),
                    (String) comboStatus.getSelectedItem()
            );

            ninjaService.cadastrar(ninja);

            JOptionPane.showMessageDialog(
                    this,
                    "Ninja cadastrado com sucesso!"
            );

            limparCampos();
            carregarNinjas();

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
                    "Erro ao cadastrar ninja: " + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Atualizar ninja
    private void atualizarNinja() {

        if (idNinjaSelecionado <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione um ninja na tabela para atualizar."
            );

            return;
        }

        try {

            Ninja ninja = new Ninja(
                    idNinjaSelecionado,
                    campoNome.getText().trim(),
                    campoVila.getText().trim(),
                    campoCla.getText().trim(),
                    (String) comboRank.getSelectedItem(),
                    campoChakra.getText().trim(),
                    (String) comboStatus.getSelectedItem()
            );

            ninjaService.atualizar(ninja);

            JOptionPane.showMessageDialog(
                    this,
                    "Ninja atualizado com sucesso!"
            );

            limparCampos();
            carregarNinjas();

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
                    "Erro ao atualizar ninja: " + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Excluir ninja
    private void excluirNinja() {

        if (idNinjaSelecionado <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione um ninja na tabela para excluir."
            );

            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Tem certeza que deseja excluir este ninja?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmacao == JOptionPane.YES_OPTION) {

            try {

                ninjaService.excluir(idNinjaSelecionado);

                JOptionPane.showMessageDialog(
                        this,
                        "Ninja excluído com sucesso!"
                );

                limparCampos();
                carregarNinjas();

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
                        "Erro ao excluir ninja: " + e.getMessage(),
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    // Limpar campos
    private void limparCampos() {

        campoNome.setText("");
        campoVila.setText("");
        campoCla.setText("");
        campoChakra.setText("");

        comboRank.setSelectedIndex(0);
        comboStatus.setSelectedIndex(0);

        idNinjaSelecionado = -1;

        tabelaNinjas.clearSelection();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            TelaNinja tela = new TelaNinja();
            tela.setVisible(true);
        });
    }
}

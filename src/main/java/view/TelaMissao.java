
package view;

import model.Missao;
import service.MissaoService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class TelaMissao extends JFrame {

    private JTextField campoTitulo;
    private JTextArea campoDescricao;
    private JTextField campoVilaOrigem;

    private JComboBox<String> comboRank;
    private JComboBox<String> comboStatus;

    private JButton botaoCadastrar;
    private JButton botaoAtualizar;
    private JButton botaoExcluir;
    private JButton botaoLimpar;

    private JTable tabelaMissoes;
    private DefaultTableModel modeloTabela;

    private MissaoService missaoService;

    private int idMissaoSelecionada = -1;

    public TelaMissao() {

        missaoService = new MissaoService();

        setTitle("Sistema de Gerenciamento Ninja - Missões");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painelPrincipal = new JPanel(
                new BorderLayout(10, 10)
        );

        painelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel titulo = new JLabel(
                "GERENCIAMENTO DE MISSÕES",
                SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        painelPrincipal.add(titulo, BorderLayout.NORTH);

        // Campos
        JPanel painelCampos = new JPanel(
                new GridLayout(5, 2, 10, 10)
        );

        campoTitulo = new JTextField();

        campoDescricao = new JTextArea(3, 20);
        campoDescricao.setLineWrap(true);
        campoDescricao.setWrapStyleWord(true);

        JScrollPane rolagemDescricao = new JScrollPane(campoDescricao);

        campoVilaOrigem = new JTextField();

        comboRank = new JComboBox<>(
                new String[]{"D", "C", "B", "A", "S"}
        );

        comboStatus = new JComboBox<>(
                new String[]{
                        "Aberta",
                        "Em andamento",
                        "Concluida",
                        "Cancelada"
                }
        );

        painelCampos.add(new JLabel("Título:"));
        painelCampos.add(campoTitulo);

        painelCampos.add(new JLabel("Descrição:"));
        painelCampos.add(rolagemDescricao);

        painelCampos.add(new JLabel("Rank da Missão:"));
        painelCampos.add(comboRank);

        painelCampos.add(new JLabel("Vila de Origem:"));
        painelCampos.add(campoVilaOrigem);

        painelCampos.add(new JLabel("Status:"));
        painelCampos.add(comboStatus);

        // Tabela
        JPanel painelCentro = new JPanel(
                new BorderLayout(10, 15)
        );

        painelCentro.add(painelCampos, BorderLayout.NORTH);

        modeloTabela = new DefaultTableModel(
                new Object[]{
                        "ID",
                        "Título",
                        "Descrição",
                        "Rank",
                        "Vila de Origem",
                        "Status"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaMissoes = new JTable(modeloTabela);

        tabelaMissoes.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tabelaMissoes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                carregarMissaoSelecionada();
            }
        });

        JScrollPane rolagemTabela = new JScrollPane(tabelaMissoes);

        painelCentro.add(rolagemTabela, BorderLayout.CENTER);

        painelPrincipal.add(painelCentro, BorderLayout.CENTER);

        // Botões
        JPanel painelBotoes = new JPanel(
                new FlowLayout()
        );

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
        botaoCadastrar.addActionListener(e -> cadastrarMissao());
        botaoAtualizar.addActionListener(e -> atualizarMissao());
        botaoExcluir.addActionListener(e -> excluirMissao());
        botaoLimpar.addActionListener(e -> limparCampos());

        carregarMissoes();
    }

    // Carregar missões na tabela
    private void carregarMissoes() {

        modeloTabela.setRowCount(0);

        try {

            List<Missao> missoes = missaoService.listarTodos();

            for (Missao missao : missoes) {

                modeloTabela.addRow(new Object[]{
                        missao.getId(),
                        missao.getTitulo(),
                        missao.getDescricao(),
                        missao.getRankMissao(),
                        missao.getVilaOrigem(),
                        missao.getStatus()
                });
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar missões: " + e.getMessage(),
                    "Erro no banco de dados",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    // Carregar dados da missão selecionada
    private void carregarMissaoSelecionada() {

        int linha = tabelaMissoes.getSelectedRow();

        if (linha >= 0) {

            idMissaoSelecionada = (int) modeloTabela.getValueAt(linha, 0);

            campoTitulo.setText(
                    modeloTabela.getValueAt(linha, 1).toString()
            );

            Object descricao = modeloTabela.getValueAt(linha, 2);

            campoDescricao.setText(
                    descricao == null ? "" : descricao.toString()
            );

            comboRank.setSelectedItem(
                    modeloTabela.getValueAt(linha, 3).toString()
            );

            campoVilaOrigem.setText(
                    modeloTabela.getValueAt(linha, 4).toString()
            );

            comboStatus.setSelectedItem(
                    modeloTabela.getValueAt(linha, 5).toString()
            );
        }
    }

    // Cadastrar missão
    private void cadastrarMissao() {

        try {

            Missao missao = new Missao(
                    campoTitulo.getText().trim(),
                    campoDescricao.getText().trim(),
                    (String) comboRank.getSelectedItem(),
                    campoVilaOrigem.getText().trim(),
                    (String) comboStatus.getSelectedItem()
            );

            missaoService.cadastrar(missao);

            JOptionPane.showMessageDialog(
                    this,
                    "Missão cadastrada com sucesso!"
            );

            limparCampos();
            carregarMissoes();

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
                    "Erro ao cadastrar missão: " + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    // Atualizar missão
    private void atualizarMissao() {

        if (idMissaoSelecionada <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione uma missão na tabela para atualizar."
            );

            return;
        }

        try {

            Missao missao = new Missao(
                    idMissaoSelecionada,
                    campoTitulo.getText().trim(),
                    campoDescricao.getText().trim(),
                    (String) comboRank.getSelectedItem(),
                    campoVilaOrigem.getText().trim(),
                    (String) comboStatus.getSelectedItem()
            );

            missaoService.atualizar(missao);

            JOptionPane.showMessageDialog(
                    this,
                    "Missão atualizada com sucesso!"
            );

            limparCampos();
            carregarMissoes();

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
                    "Erro ao atualizar missão: " + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    // Excluir missão
    private void excluirMissao() {

        if (idMissaoSelecionada <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione uma missão na tabela para excluir."
            );

            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Tem certeza que deseja excluir esta missão?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmacao == JOptionPane.YES_OPTION) {

            try {

                missaoService.excluir(idMissaoSelecionada);

                JOptionPane.showMessageDialog(
                        this,
                        "Missão excluída com sucesso!"
                );

                limparCampos();
                carregarMissoes();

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
                        "Erro ao excluir missão: " + e.getMessage(),
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                );

                e.printStackTrace();
            }
        }
    }

    // Limpar campos
    private void limparCampos() {

        campoTitulo.setText("");
        campoDescricao.setText("");
        campoVilaOrigem.setText("");

        comboRank.setSelectedIndex(0);
        comboStatus.setSelectedIndex(0);

        idMissaoSelecionada = -1;

        tabelaMissoes.clearSelection();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            TelaMissao tela = new TelaMissao();
            tela.setVisible(true);
        });
    }
}

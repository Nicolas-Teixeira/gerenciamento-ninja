package view;

import model.Missao;
import model.Ninja;
import model.NinjaMissao;
import service.MissaoService;
import service.NinjaMissaoService;
import service.NinjaService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TelaVincularMissao extends JFrame {

    private JComboBox<Ninja> comboNinja;
    private JComboBox<Missao> comboMissao;
    private JComboBox<String> comboFuncao;

    private JButton botaoVincular;
    private JButton botaoRemover;
    private JButton botaoAtualizarListas;

    private JTable tabelaVinculos;
    private DefaultTableModel modeloTabela;

    private NinjaService ninjaService;
    private MissaoService missaoService;
    private NinjaMissaoService ninjaMissaoService;

    public TelaVincularMissao() {

        ninjaService = new NinjaService();
        missaoService = new MissaoService();
        ninjaMissaoService = new NinjaMissaoService();

        setTitle("Sistema de Gerenciamento Ninja - Vínculo Ninja x Missão");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));

        painelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel titulo = new JLabel(
                "VINCULAR NINJA A MISSÃO",
                SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        painelPrincipal.add(titulo, BorderLayout.NORTH);

        // Campos
        JPanel painelCampos = new JPanel(new GridLayout(3, 2, 10, 10));

        comboNinja = new JComboBox<>();
        comboMissao = new JComboBox<>();

        comboFuncao = new JComboBox<>(
                new String[]{
                        "Líder",
                        "Ataque",
                        "Suporte",
                        "Sensorial",
                        "Médico",
                        "Defesa"
                }
        );

        // Como Ninja e Missao não têm toString(), o texto de cada
        // item do combo é definido aqui na tela.
        comboNinja.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> lista, Object valor, int indice,
                    boolean selecionado, boolean comFoco) {

                super.getListCellRendererComponent(
                        lista, valor, indice, selecionado, comFoco);

                if (valor instanceof Ninja) {
                    Ninja ninja = (Ninja) valor;
                    setText(ninja.getNome() + " (" + ninja.getRankNinja() + ")");
                }

                return this;
            }
        });

        comboMissao.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> lista, Object valor, int indice,
                    boolean selecionado, boolean comFoco) {

                super.getListCellRendererComponent(
                        lista, valor, indice, selecionado, comFoco);

                if (valor instanceof Missao) {
                    Missao missao = (Missao) valor;
                    setText(missao.getTitulo() +
                            " (Rank " + missao.getRankMissao() + ")");
                }

                return this;
            }
        });

        painelCampos.add(new JLabel("Ninja:"));
        painelCampos.add(comboNinja);

        painelCampos.add(new JLabel("Missão:"));
        painelCampos.add(comboMissao);

        painelCampos.add(new JLabel("Função:"));
        painelCampos.add(comboFuncao);

        // Tabela
        JPanel painelCentro = new JPanel(new BorderLayout(10, 15));

        painelCentro.add(painelCampos, BorderLayout.NORTH);

        modeloTabela = new DefaultTableModel(
                new Object[]{
                        "ID", "Ninja", "Missão", "Função", "Data de Participação"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaVinculos = new JTable(modeloTabela);

        tabelaVinculos.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane rolagem = new JScrollPane(tabelaVinculos);

        painelCentro.add(rolagem, BorderLayout.CENTER);

        painelPrincipal.add(painelCentro, BorderLayout.CENTER);

        // Botões
        JPanel painelBotoes = new JPanel(new FlowLayout());

        botaoVincular = new JButton("Vincular");
        botaoRemover = new JButton("Remover Vínculo");
        botaoAtualizarListas = new JButton("Atualizar Listas");

        painelBotoes.add(botaoVincular);
        painelBotoes.add(botaoRemover);
        painelBotoes.add(botaoAtualizarListas);

        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);

        add(painelPrincipal);

        
        botaoVincular.addActionListener(e -> vincular());
        botaoRemover.addActionListener(e -> removerVinculo());
        botaoAtualizarListas.addActionListener(e -> {
            carregarCombos();
            carregarVinculos();
        });

        carregarCombos();
        carregarVinculos();
    }

  
    private void carregarCombos() {

        try {

            comboNinja.removeAllItems();

            for (Ninja ninja : ninjaService.listarTodos()) {
                comboNinja.addItem(ninja);
            }

            comboMissao.removeAllItems();

            for (Missao missao : missaoService.listarTodos()) {
                comboMissao.addItem(missao);
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar ninjas e missões: " + e.getMessage(),
                    "Erro no banco de dados",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    
    private void carregarVinculos() {

        modeloTabela.setRowCount(0);

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try {

            List<NinjaMissao> vinculos = ninjaMissaoService.listarTodos();

            for (NinjaMissao vinculo : vinculos) {

                modeloTabela.addRow(new Object[]{
                        vinculo.getId(),
                        vinculo.getNomeNinja(),
                        vinculo.getTituloMissao(),
                        vinculo.getFuncao(),
                        vinculo.getDataParticipacao().format(formato)
                });
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar vínculos: " + e.getMessage(),
                    "Erro no banco de dados",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

 
    private void vincular() {

        Ninja ninja = (Ninja) comboNinja.getSelectedItem();
        Missao missao = (Missao) comboMissao.getSelectedItem();
        String funcao = (String) comboFuncao.getSelectedItem();

        int idNinja = (ninja == null) ? 0 : ninja.getId();
        int idMissao = (missao == null) ? 0 : missao.getId();

        try {

           
            ninjaMissaoService.vincular(idNinja, idMissao, funcao);

            JOptionPane.showMessageDialog(
                    this,
                    "Vínculo realizado com sucesso!"
            );

            carregarVinculos();

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Regra de negócio violada",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao vincular: " + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    // Remover vínculo selecionado
    private void removerVinculo() {

        int linha = tabelaVinculos.getSelectedRow();

        if (linha < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione um vínculo na tabela para remover."
            );

            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Tem certeza que deseja remover este vínculo?",
                "Confirmar remoção",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmacao == JOptionPane.YES_OPTION) {

            try {

                int idVinculo = (int) modeloTabela.getValueAt(linha, 0);

                ninjaMissaoService.excluir(idVinculo);

                JOptionPane.showMessageDialog(
                        this,
                        "Vínculo removido com sucesso!"
                );

                carregarVinculos();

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
                        "Erro ao remover vínculo: " + e.getMessage(),
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                );

                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            TelaVincularMissao tela = new TelaVincularMissao();
            tela.setVisible(true);
        });
    }
}
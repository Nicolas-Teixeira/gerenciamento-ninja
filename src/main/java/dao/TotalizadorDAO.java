package dao;

import connection.Conexao;
import model.Totalizador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class TotalizadorDAO {

    // CALCULAR os totalizadores a partir das tabelas (não salva nada)
    public List<Totalizador> calcular() throws SQLException {

        List<Totalizador> lista = new ArrayList<>();

        try (Connection conexao = obterConexao()) {

            agrupar(conexao,
                    "SELECT vila, COUNT(*) FROM tb_ninja GROUP BY vila ORDER BY vila",
                    "Ninjas na vila ", lista);

            agrupar(conexao,
                    "SELECT rank_ninja, COUNT(*) FROM tb_ninja GROUP BY rank_ninja ORDER BY rank_ninja",
                    "Ninjas com rank ", lista);

            agrupar(conexao,
                    "SELECT natureza_chakra, COUNT(*) FROM tb_ninja GROUP BY natureza_chakra ORDER BY natureza_chakra",
                    "Ninjas com natureza de chakra ", lista);

            agrupar(conexao,
                    "SELECT rank_missao, COUNT(*) FROM tb_missao GROUP BY rank_missao ORDER BY rank_missao",
                    "Missões de rank ", lista);

            agrupar(conexao,
                    "SELECT status, COUNT(*) FROM tb_missao GROUP BY status ORDER BY status",
                    "Missões com status ", lista);

            lista.add(new Totalizador(
                    "Ninjas vinculados a missões",
                    escalar(conexao,
                            "SELECT COUNT(DISTINCT id_ninja) FROM tb_ninja_missao")));

            lista.add(new Totalizador(
                    "Missões sem nenhum ninja vinculado",
                    escalar(conexao,
                            "SELECT COUNT(*) FROM tb_missao m WHERE NOT EXISTS " +
                            "(SELECT 1 FROM tb_ninja_missao nm WHERE nm.id_missao = m.id)")));
        }

        return lista;
    }

    // SALVAR todos os totalizadores em tb_totalizador_ninja (tudo ou nada)
    public void salvar(List<Totalizador> totalizadores) throws SQLException {

        String sql = "INSERT INTO tb_totalizador_ninja " +
                "(descricao, quantidade, data_geracao) VALUES (?, ?, ?)";

        try (Connection conexao = obterConexao()) {

            conexao.setAutoCommit(false);

            try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

                for (Totalizador t : totalizadores) {
                    stmt.setString(1, t.getDescricao());
                    stmt.setInt(2, t.getQuantidade());
                    stmt.setTimestamp(3, Timestamp.valueOf(t.getDataGeracao()));
                    stmt.addBatch();
                }

                stmt.executeBatch();
                conexao.commit();

            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        }
    }

    // LISTAR histórico já salvo (mais recentes primeiro)
    public List<Totalizador> listarTodos() throws SQLException {

        String sql = "SELECT id, descricao, quantidade, data_geracao " +
                "FROM tb_totalizador_ninja ORDER BY data_geracao DESC, id";

        List<Totalizador> lista = new ArrayList<>();

        try (Connection conexao = obterConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Totalizador t = new Totalizador();
                t.setId(rs.getInt("id"));
                t.setDescricao(rs.getString("descricao"));
                t.setQuantidade(rs.getInt("quantidade"));
                t.setDataGeracao(rs.getTimestamp("data_geracao").toLocalDateTime());
                lista.add(t);
            }
        }

        return lista;
    }

    // ---------- auxiliares ----------

    private Connection obterConexao() throws SQLException {

        Connection conexao = Conexao.conectar();

        if (conexao == null) {
            throw new SQLException("Não foi possível conectar ao banco de dados.");
        }

        return conexao;
    }

    // Consulta com 2 colunas (chave, quantidade) -> um totalizador por linha
    private void agrupar(Connection conexao, String sql, String prefixo,
                         List<Totalizador> lista) throws SQLException {

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Totalizador(prefixo + rs.getString(1), rs.getInt(2)));
            }
        }
    }

    // Consulta que devolve um único número
    private int escalar(Connection conexao, String sql) throws SQLException {

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            return rs.next() ? rs.getInt(1) : 0;
        }
    }
}

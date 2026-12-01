
package dao;

import connection.Conexao;
import model.Missao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MissaoDAO {

    // Cadastrar missão
    public void inserir(Missao missao) throws SQLException {

        String sql = "INSERT INTO tb_missao " +
                "(titulo, descricao, rank_missao, vila_origem, status) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, missao.getTitulo());
            stmt.setString(2, missao.getDescricao());
            stmt.setString(3, missao.getRankMissao());
            stmt.setString(4, missao.getVilaOrigem());
            stmt.setString(5, missao.getStatus());

            stmt.executeUpdate();

            System.out.println("Missão cadastrada com sucesso!");
        }
    }

    // Listar todas as missões
    public List<Missao> listarTodos() throws SQLException {

        String sql = "SELECT * FROM tb_missao ORDER BY id";

        List<Missao> missoes = new ArrayList<>();

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {

                Missao missao = new Missao(
                        resultado.getInt("id"),
                        resultado.getString("titulo"),
                        resultado.getString("descricao"),
                        resultado.getString("rank_missao"),
                        resultado.getString("vila_origem"),
                        resultado.getString("status")
                );

                missoes.add(missao);
            }
        }

        return missoes;
    }

    // Atualizar missão
    public void atualizar(Missao missao) throws SQLException {

        String sql = "UPDATE tb_missao SET " +
                "titulo = ?, descricao = ?, rank_missao = ?, " +
                "vila_origem = ?, status = ? WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, missao.getTitulo());
            stmt.setString(2, missao.getDescricao());
            stmt.setString(3, missao.getRankMissao());
            stmt.setString(4, missao.getVilaOrigem());
            stmt.setString(5, missao.getStatus());
            stmt.setInt(6, missao.getId());

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Missão atualizada com sucesso!");
            } else {
                System.out.println("Missão não encontrada.");
            }
        }
    }

    // Excluir missão
    public void excluir(int id) throws SQLException {

        String sql = "DELETE FROM tb_missao WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Missão excluída com sucesso!");
            } else {
                System.out.println("Missão não encontrada.");
            }
        }
    }
}


package dao;

import connection.Conexao;
import model.Ninja;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NinjaDAO {

    // CADASTRAR NINJA
    public void inserir(Ninja ninja) throws SQLException {

        String sql = "INSERT INTO tb_ninja " +
                "(nome, vila, cla, rank_ninja, natureza_chakra, status) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, ninja.getNome());
            stmt.setString(2, ninja.getVila());
            stmt.setString(3, ninja.getCla());
            stmt.setString(4, ninja.getRankNinja());
            stmt.setString(5, ninja.getNaturezaChakra());
            stmt.setString(6, ninja.getStatus());

            stmt.executeUpdate();

            System.out.println("Ninja cadastrado com sucesso!");
        }
    }

    // LISTAR TODOS OS NINJAS
    public List<Ninja> listarTodos() throws SQLException {

        String sql = "SELECT * FROM tb_ninja ORDER BY id";

        List<Ninja> ninjas = new ArrayList<>();

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {

                Ninja ninja = new Ninja(
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getString("vila"),
                        resultado.getString("cla"),
                        resultado.getString("rank_ninja"),
                        resultado.getString("natureza_chakra"),
                        resultado.getString("status")
                );

                ninjas.add(ninja);
            }
        }

        return ninjas;
    }

    // ATUALIZAR NINJA
    public void atualizar(Ninja ninja) throws SQLException {

        String sql = "UPDATE tb_ninja SET " +
                "nome = ?, vila = ?, cla = ?, rank_ninja = ?, " +
                "natureza_chakra = ?, status = ? " +
                "WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, ninja.getNome());
            stmt.setString(2, ninja.getVila());
            stmt.setString(3, ninja.getCla());
            stmt.setString(4, ninja.getRankNinja());
            stmt.setString(5, ninja.getNaturezaChakra());
            stmt.setString(6, ninja.getStatus());
            stmt.setInt(7, ninja.getId());

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Ninja atualizado com sucesso!");
            } else {
                System.out.println("Ninja não encontrado.");
            }
        }
    }

    // EXCLUIR NINJA
    public void excluir(int id) throws SQLException {

        String sql = "DELETE FROM tb_ninja WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Ninja excluído com sucesso!");
            } else {
                System.out.println("Ninja não encontrado.");
            }
        }
    }
}

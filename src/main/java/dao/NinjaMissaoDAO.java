package dao;

import connection.Conexao;
import model.NinjaMissao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NinjaMissaoDAO {

    // VINCULAR NINJA A MISSÃO
    public void inserir(NinjaMissao vinculo) throws SQLException {

        String sql = "INSERT INTO tb_ninja_missao " +
                "(id_ninja, id_missao, funcao, data_participacao) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, vinculo.getIdNinja());
            stmt.setInt(2, vinculo.getIdMissao());
            stmt.setString(3, vinculo.getFuncao());
            stmt.setDate(4, Date.valueOf(vinculo.getDataParticipacao()));

            stmt.executeUpdate();

            System.out.println("Vínculo cadastrado com sucesso!");
        }
    }

    // VERIFICAR SE O NINJA JÁ ESTÁ NESSA MISSÃO
    public boolean existeVinculo(int idNinja, int idMissao) throws SQLException {

        String sql = "SELECT 1 FROM tb_ninja_missao " +
                "WHERE id_ninja = ? AND id_missao = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idNinja);
            stmt.setInt(2, idMissao);

            try (ResultSet resultado = stmt.executeQuery()) {
                return resultado.next();
            }
        }
    }

    // LISTAR VÍNCULOS (com nome do ninja e título da missão)
    public List<NinjaMissao> listarTodos() throws SQLException {

        String sql = "SELECT nm.id, nm.id_ninja, nm.id_missao, nm.funcao, " +
                "nm.data_participacao, n.nome AS nome_ninja, " +
                "m.titulo AS titulo_missao " +
                "FROM tb_ninja_missao nm " +
                "JOIN tb_ninja n ON n.id = nm.id_ninja " +
                "JOIN tb_missao m ON m.id = nm.id_missao " +
                "ORDER BY nm.id";

        List<NinjaMissao> vinculos = new ArrayList<>();

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {

                NinjaMissao vinculo = new NinjaMissao();
                vinculo.setId(resultado.getInt("id"));
                vinculo.setIdNinja(resultado.getInt("id_ninja"));
                vinculo.setIdMissao(resultado.getInt("id_missao"));
                vinculo.setFuncao(resultado.getString("funcao"));
                vinculo.setDataParticipacao(
                        resultado.getDate("data_participacao").toLocalDate());
                vinculo.setNomeNinja(resultado.getString("nome_ninja"));
                vinculo.setTituloMissao(resultado.getString("titulo_missao"));

                vinculos.add(vinculo);
            }
        }

        return vinculos;
    }

    // REMOVER VÍNCULO
    public void excluir(int id) throws SQLException {

        String sql = "DELETE FROM tb_ninja_missao WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Vínculo removido com sucesso!");
            } else {
                System.out.println("Vínculo não encontrado.");
            }
        }
    }
}

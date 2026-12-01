
package service;

import dao.MissaoDAO;
import model.Missao;

import java.sql.SQLException;
import java.util.List;

public class MissaoService {

    private final MissaoDAO missaoDAO;

    public MissaoService() {
        this.missaoDAO = new MissaoDAO();
    }

    // Cadastrar missão
    public void cadastrar(Missao missao) throws SQLException {

        validarMissao(missao);

        missaoDAO.inserir(missao);
    }

    // Listar missões
    public List<Missao> listarTodos() throws SQLException {

        return missaoDAO.listarTodos();
    }

    // Atualizar missão
    public void atualizar(Missao missao) throws SQLException {

        if (missao == null || missao.getId() <= 0) {
            throw new IllegalArgumentException(
                    "ID da missão inválido."
            );
        }

        validarMissao(missao);

        missaoDAO.atualizar(missao);
    }

    // Excluir missão
    public void excluir(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "ID da missão inválido."
            );
        }

        missaoDAO.excluir(id);
    }

    // Validar dados da missão
    private void validarMissao(Missao missao) {

        if (missao == null) {
            throw new IllegalArgumentException(
                    "Missão não informada."
            );
        }

        if (missao.getTitulo() == null ||
                missao.getTitulo().isBlank()) {

            throw new IllegalArgumentException(
                    "O título da missão é obrigatório."
            );
        }

        if (missao.getVilaOrigem() == null ||
                missao.getVilaOrigem().isBlank()) {

            throw new IllegalArgumentException(
                    "A vila de origem é obrigatória."
            );
        }

        if (!List.of("D", "C", "B", "A", "S")
                .contains(missao.getRankMissao())) {

            throw new IllegalArgumentException(
                    "Rank de missão inválido."
            );
        }

        if (!List.of(
                "Aberta",
                "Em andamento",
                "Concluida",
                "Cancelada"
        ).contains(missao.getStatus())) {

            throw new IllegalArgumentException(
                    "Status da missão inválido."
            );
        }
    }
}


package service;

import dao.NinjaDAO;
import model.Ninja;

import java.sql.SQLException;
import java.util.List;

public class NinjaService {

    private final NinjaDAO ninjaDAO;

    public NinjaService() {
        this.ninjaDAO = new NinjaDAO();
    }

    // CADASTRAR
    public void cadastrar(Ninja ninja) throws SQLException {

        validarNinja(ninja);

        ninjaDAO.inserir(ninja);
    }

    // LISTAR
    public List<Ninja> listarTodos() throws SQLException {

        return ninjaDAO.listarTodos();
    }

    // ATUALIZAR
    public void atualizar(Ninja ninja) throws SQLException {

        if (ninja.getId() <= 0) {
            throw new IllegalArgumentException("ID do ninja inválido.");
        }

        validarNinja(ninja);

        ninjaDAO.atualizar(ninja);
    }

    // EXCLUIR
    public void excluir(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("ID do ninja inválido.");
        }

        ninjaDAO.excluir(id);
    }

    // VALIDAR DADOS
    private void validarNinja(Ninja ninja) {

        if (ninja == null) {
            throw new IllegalArgumentException("Ninja não informado.");
        }

        if (ninja.getNome() == null || ninja.getNome().isBlank()) {
            throw new IllegalArgumentException("O nome é obrigatório.");
        }

        if (ninja.getVila() == null || ninja.getVila().isBlank()) {
            throw new IllegalArgumentException("A vila é obrigatória.");
        }

        if (ninja.getCla() == null || ninja.getCla().isBlank()) {
            throw new IllegalArgumentException("O clã é obrigatório.");
        }

        if (ninja.getNaturezaChakra() == null ||
                ninja.getNaturezaChakra().isBlank()) {
            throw new IllegalArgumentException("A natureza do chakra é obrigatória.");
        }

        if (!List.of("Genin", "Chunin", "Jounin", "Kage")
                .contains(ninja.getRankNinja())) {
            throw new IllegalArgumentException("Rank de ninja inválido.");
        }

        if (!List.of("Ativo", "Inativo").contains(ninja.getStatus())) {
            throw new IllegalArgumentException("Status de ninja inválido.");
        }
    }
}

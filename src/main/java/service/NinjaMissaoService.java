package service;

import dao.MissaoDAO;
import dao.NinjaDAO;
import dao.NinjaMissaoDAO;
import model.Missao;
import model.Ninja;
import model.NinjaMissao;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class NinjaMissaoService {

    // REGRA DE NEGÓCIO (Q4): rank do ninja -> ranks de missão permitidos
    private static final Map<String, List<String>> MISSOES_PERMITIDAS = Map.of(
            "Genin",  List.of("D", "C"),
            "Chunin", List.of("D", "C", "B"),
            "Jounin", List.of("D", "C", "B", "A", "S"),
            "Kage",   List.of("A", "S")
    );

    private static final List<String> FUNCOES_VALIDAS = List.of(
            "Líder", "Ataque", "Suporte", "Sensorial", "Médico", "Defesa"
    );

    private final NinjaMissaoDAO ninjaMissaoDAO;
    private final NinjaDAO ninjaDAO;
    private final MissaoDAO missaoDAO;

    public NinjaMissaoService() {
        this.ninjaMissaoDAO = new NinjaMissaoDAO();
        this.ninjaDAO = new NinjaDAO();
        this.missaoDAO = new MissaoDAO();
    }

    // VINCULAR NINJA A MISSÃO
    // Lança IllegalArgumentException se alguma regra for violada.
    // Nesse caso nada é salvo no banco.
    public void vincular(int idNinja, int idMissao, String funcao)
            throws SQLException {

        if (idNinja <= 0) {
            throw new IllegalArgumentException("Selecione um ninja.");
        }

        if (idMissao <= 0) {
            throw new IllegalArgumentException("Selecione uma missão.");
        }

        if (!FUNCOES_VALIDAS.contains(funcao)) {
            throw new IllegalArgumentException("Função inválida.");
        }

        Ninja ninja = buscarNinja(idNinja);
        Missao missao = buscarMissao(idMissao);

        if (ninja == null) {
            throw new IllegalArgumentException("Ninja não encontrado.");
        }

        if (missao == null) {
            throw new IllegalArgumentException("Missão não encontrada.");
        }

        validarRank(ninja, missao);

        if (ninjaMissaoDAO.existeVinculo(idNinja, idMissao)) {
            throw new IllegalArgumentException(
                    ninja.getNome() + " já está vinculado a esta missão.");
        }

        ninjaMissaoDAO.inserir(new NinjaMissao(idNinja, idMissao, funcao));
    }

    // LISTAR VÍNCULOS
    public List<NinjaMissao> listarTodos() throws SQLException {

        return ninjaMissaoDAO.listarTodos();
    }

    // REMOVER VÍNCULO
    public void excluir(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("ID do vínculo inválido.");
        }

        ninjaMissaoDAO.excluir(id);
    }

    // BUSCAS (usam o listarTodos que já existe nos DAOs de vocês)
    private Ninja buscarNinja(int id) throws SQLException {

        return ninjaDAO.listarTodos().stream()
                .filter(n -> n.getId() == id)
                .findFirst()
                .orElse(null);
    }

    private Missao buscarMissao(int id) throws SQLException {

        return missaoDAO.listarTodos().stream()
                .filter(m -> m.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // REGRA DO RANK
    private void validarRank(Ninja ninja, Missao missao) {

        List<String> permitidas = MISSOES_PERMITIDAS.get(ninja.getRankNinja());

        if (permitidas == null) {
            throw new IllegalArgumentException(
                    "Rank do ninja desconhecido: " + ninja.getRankNinja());
        }

        if (!permitidas.contains(missao.getRankMissao())) {
            throw new IllegalArgumentException(
                    ninja.getNome() + " é " + ninja.getRankNinja() +
                    " e não pode participar de missão rank " +
                    missao.getRankMissao() + ".\n" +
                    "Ranks permitidos: " + String.join(", ", permitidas));
        }
    }
}

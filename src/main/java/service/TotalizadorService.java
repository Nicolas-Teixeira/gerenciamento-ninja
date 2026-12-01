package service;

import dao.TotalizadorDAO;
import model.Totalizador;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class TotalizadorService {

    private final TotalizadorDAO totalizadorDAO;

    public TotalizadorService() {
        this.totalizadorDAO = new TotalizadorDAO();
    }

    // Calcula os totalizadores, carimba todos com a mesma data/hora
    // e salva em tb_totalizador_ninja. Retorna o que foi gerado.
    public List<Totalizador> gerarESalvar() throws SQLException {

        List<Totalizador> lista = totalizadorDAO.calcular();

        LocalDateTime agora = LocalDateTime.now();

        for (Totalizador t : lista) {
            t.setDataGeracao(agora);
        }

        totalizadorDAO.salvar(lista);

        return lista;
    }

    public List<Totalizador> listarHistorico() throws SQLException {

        return totalizadorDAO.listarTodos();
    }
}
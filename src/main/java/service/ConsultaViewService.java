package service;

import dao.ConsultaViewDAO;
import model.ResultadoConsulta;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ConsultaViewService {

    private static final Map<String, String> VIEWS = new LinkedHashMap<>();

    static {
        VIEWS.put("Ninjas e suas missões", "vw_ninja_missoes");
        VIEWS.put("Total de ninjas por vila", "vw_total_ninjas_por_vila");
        VIEWS.put("Total de missões por rank", "vw_total_missoes_por_rank");
        VIEWS.put("Missões sem ninjas", "vw_missoes_sem_ninjas");
    }

    private final ConsultaViewDAO consultaViewDAO;

    public ConsultaViewService() {
        this.consultaViewDAO = new ConsultaViewDAO();
    }

    public List<String> listarViews() {
        return new ArrayList<>(VIEWS.keySet());
    }

    public ResultadoConsulta consultar(String rotulo) throws SQLException {

        String nomeView = VIEWS.get(rotulo);

        if (nomeView == null) {
            throw new IllegalArgumentException("Selecione uma view válida.");
        }

        return consultaViewDAO.consultar(nomeView);
    }
}

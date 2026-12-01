package model;

import java.util.List;

// Resultado genérico de uma consulta a uma view (colunas + linhas)
public class ResultadoConsulta {

    private final List<String> colunas;
    private final List<Object[]> linhas;

    public ResultadoConsulta(List<String> colunas, List<Object[]> linhas) {
        this.colunas = colunas;
        this.linhas = linhas;
    }

    public List<String> getColunas() {
        return colunas;
    }

    public List<Object[]> getLinhas() {
        return linhas;
    }
}

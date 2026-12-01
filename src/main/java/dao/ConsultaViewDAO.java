package dao;

import connection.Conexao;
import model.ResultadoConsulta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConsultaViewDAO {

    public ResultadoConsulta consultar(String nomeView) throws SQLException {

        String sql = "SELECT * FROM " + nomeView;

        Connection conexao = Conexao.conectar();

        if (conexao == null) {
            throw new SQLException("Não foi possível conectar ao banco de dados.");
        }

        try (conexao;
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            ResultSetMetaData meta = rs.getMetaData();
            int total = meta.getColumnCount();

            List<String> colunas = new ArrayList<>();
            for (int i = 1; i <= total; i++) {
                colunas.add(meta.getColumnLabel(i));
            }

            List<Object[]> linhas = new ArrayList<>();
            while (rs.next()) {
                Object[] linha = new Object[total];
                for (int i = 1; i <= total; i++) {
                    linha[i - 1] = rs.getObject(i);
                }
                linhas.add(linha);
            }

            return new ResultadoConsulta(colunas, linhas);
        }
    }
}
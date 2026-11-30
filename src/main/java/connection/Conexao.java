
package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/db_gerenciamento_ninja";

    private static final String USUARIO = "postgres";

    private static final String SENHA = "Nicolas2005%";

    public static Connection conectar() {

        try {
            Connection conexao = DriverManager.getConnection(
                    URL,
                    USUARIO,
                    SENHA
            );

            System.out.println("Conexão com PostgreSQL realizada com sucesso!");

            return conexao;

        } catch (SQLException e) {

            System.out.println("Erro ao conectar com o banco de dados:");
            e.printStackTrace();

            return null;
        }
    }
}

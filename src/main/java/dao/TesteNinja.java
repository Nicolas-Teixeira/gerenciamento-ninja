
package dao;

import model.Ninja;

import java.sql.SQLException;
import java.util.List;

public class TesteNinja {

    public static void main(String[] args) {

        NinjaDAO ninjaDAO = new NinjaDAO();

        try {

            // 1. Criar um ninja de teste
            Ninja ninja = new Ninja(
                    "Rock Lee",
                    "Konoha",
                    "Lee",
                    "Genin",
                    "Taijutsu",
                    "Ativo"
            );

            // 2. Cadastrar o ninja
            ninjaDAO.inserir(ninja);

            // 3. Consultar todos os ninjas
            System.out.println("\n===== LISTA DE NINJAS =====");

            List<Ninja> ninjas = ninjaDAO.listarTodos();

            for (Ninja n : ninjas) {

                System.out.println(
                        "ID: " + n.getId() +
                                " | Nome: " + n.getNome() +
                                " | Vila: " + n.getVila() +
                                " | Clã: " + n.getCla() +
                                " | Rank: " + n.getRankNinja() +
                                " | Chakra: " + n.getNaturezaChakra() +
                                " | Status: " + n.getStatus()
                );
            }

        } catch (SQLException e) {

            System.out.println("Erro ao executar operação:");
            e.printStackTrace();
        }
    }
}

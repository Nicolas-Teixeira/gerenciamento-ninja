package service;

import model.Ninja;

import java.sql.SQLException;
import java.util.List;

public class TesteNinjaService {

    public static void main(String[] args) {

        NinjaService service = new NinjaService();

        try {
            // Teste 1: listar ninjas
            System.out.println("===== NINJAS CADASTRADOS =====");

            List<Ninja> ninjas = service.listarTodos();

            for (Ninja ninja : ninjas) {
                System.out.println(
                        ninja.getId() + " - " +
                                ninja.getNome() + " - " +
                                ninja.getRankNinja()
                );
            }

            // Teste 2: validar dados incorretos
            System.out.println("\n===== TESTE DE VALIDAÇÃO =====");

            Ninja ninjaInvalido = new Ninja(
                    "Teste",
                    "Konoha",
                    "Teste",
                    "Hokage",
                    "Fogo",
                    "Ativo"
            );

            service.cadastrar(ninjaInvalido);

        } catch (IllegalArgumentException e) {
            System.out.println("Validação funcionando: " + e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro no banco de dados:");
            e.printStackTrace();
        }
    }
}
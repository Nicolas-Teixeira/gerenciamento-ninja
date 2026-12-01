package service;

import java.sql.SQLException;

public class TesteNinjaMissaoService {

    public static void main(String[] args) {

        NinjaMissaoService service = new NinjaMissaoService();

        // IDs do enunciado: ninjas 1=Naruto(Genin) 5=Gaara(Kage)
        //                   missões 1=D 4=A

        // Teste 1: Naruto (Genin) em missão A -> deve ser BLOQUEADO
        testar(service, 1, 4, "Ataque", "Naruto (Genin) na missão A");

        // Teste 2: Gaara (Kage) em missão D -> deve ser BLOQUEADO
        testar(service, 5, 1, "Defesa", "Gaara (Kage) na missão D");

        // Teste 3: Naruto já vinculado à missão 1 -> deve ser BLOQUEADO (duplicado)
        testar(service, 1, 1, "Ataque", "Naruto repetido na missão 1");
    }

    private static void testar(NinjaMissaoService service, int idNinja,
                               int idMissao, String funcao, String descricao) {

        System.out.println("\n--- " + descricao + " ---");

        try {
            service.vincular(idNinja, idMissao, funcao);
            System.out.println("SALVOU (verifique se isso era esperado)");

        } catch (IllegalArgumentException e) {
            System.out.println("Regra funcionando: " + e.getMessage());

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

import dao.CampanhaDAO;
import dao.Conexao;
import dao.DoacaoDAO;
import model.Campanha;
import model.Doacao;

public class Main {

    public static void main(String[] args) {

        // 1. Testar conexão
        try (Connection con = Conexao.getConexao()) {
            System.out.println("Conectado ao PostgreSQL!");
        } catch (SQLException e) {
            System.out.println("Erro na conexão: " + e.getMessage());
            return;
        }

        // 2. Criar os DAOs
        CampanhaDAO campanhaDAO = new CampanhaDAO();
        DoacaoDAO doacaoDAO = new DoacaoDAO();

        // 3. Buscar campanhas do banco
        ArrayList<Campanha> campanhas = campanhaDAO.listar();

        System.out.println("\n===== CAMPANHAS =====");

        // 4. Buscar as doações de cada campanha
        for (Campanha campanha : campanhas) {

            ArrayList<Doacao> doacoes =
                    doacaoDAO.listarPorCampanha(campanha);

            // Associar as doações à campanha
            campanha.setDoacoes(doacoes);

            // Exibir informações
            System.out.println("\nCampanha: " + campanha.getTitulo());
            System.out.println("ID: " + campanha.getIdCampanha());
            System.out.println("Meta: R$ " + campanha.getMetaValor());
            System.out.println("Quantidade de doações: " + doacoes.size());
            System.out.println("Valor arrecadado: R$ "
                    + campanha.getValorArrecadado());
            System.out.println("Situação: " + campanha.getSituacao());
        }
    }
}

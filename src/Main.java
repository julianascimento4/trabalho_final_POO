import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;

import dao.CampanhaDAO;
import dao.Conexao;
import dao.DoacaoDAO;
import model.Campanha;
import model.Doacao;
import model.Doador;

public class Main {
    public static void main(String[] args) {

        // Teste da conexão
        try (Connection con = Conexao.getConexao()) {
            System.out.println("Conectado!");
        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
            return;
        }
        // Teste CampanhaDAO
        for(Campanha c : new CampanhaDAO().listar()) {
            System.err.println(c);
        }

        // Teste DoacaoDAO
        Campanha camp = new CampanhaDAO().listar().get(0);
        Doador doador = new Doador("Maria Teste", "12345678901", "1234",
                           "85988888888", "maria@teste.com", "Rua B, 20");

        Doacao doacao = new Doacao(doador, camp, LocalDate.now(), "Doação de teste", 50.00);

        if (new DoacaoDAO().inserir(doacao)) {
            System.out.println("Doação inserida! id: " + doacao.getId());
        } else {
            System.out.println("Falha ao inserir a doação.");
        }
            System.out.println("Doações criadas: " + Doacao.getTotalDoacoes());

        
        Campanha campan = new CampanhaDAO().listar().get(0);
        campan.setDoacoes(new DoacaoDAO().listarPorCampanha(campan));
        System.out.println(campan);
    }
}
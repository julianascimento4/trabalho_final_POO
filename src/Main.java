import java.sql.Connection;
import java.sql.SQLException;
import dao.CampanhaDAO;
import dao.Conexao;
import model.Campanha;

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

    }
    
}
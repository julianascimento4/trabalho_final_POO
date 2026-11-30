import java.sql.Connection;
import java.sql.SQLException;
import dao.Conexao;

public class Main {
    public static void main(String[] args) {
        try (Connection con = Conexao.getConexao()) {
            System.out.println("Conectado!");
        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
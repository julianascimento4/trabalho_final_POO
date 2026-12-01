import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;

import dao.CampanhaDAO;
import dao.Conexao;
import excecoes.ValorInvalidoException;
import model.Campanha;
import model.Doacao;
import model.Doador;
import model.Instituicao;

public class Main {
    public static void main(String[] args) {

        // 1. Teste da conexão
        try (Connection con = Conexao.getConexao()) {
            System.out.println("Conectado!");
        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
            return;
        }

        // 2. Objetos de teste
        Instituicao inst = new Instituicao("Instituicao Teste 2", "12345678000199",
                "1234", "Rua A, 10", "inst@teste.com", "85999999999");
        Campanha camp = new Campanha("C002", "Campanha de teste 2",
                "Teste do sistema", inst, 1000.00);

        // 3. Inserir a campanha no banco
        CampanhaDAO dao = new CampanhaDAO();
        if (dao.inserir(camp)) {
            System.out.println("Campanha inserida!");
        } else {
            System.out.println("Falha ao inserir a campanha.");
        }

        // 4. Testar o valor arrecadado (calculado) e a exceção
        Doador doador = new Doador("Maria", "12345678901", "1234",
                "85988888888", "maria@teste.com", "Rua B, 20");
        try {
            camp.receberDoacao(new Doacao(doador, camp, LocalDate.now(), "Doacao de teste", 250.00));
            System.out.println(camp);
            System.out.println("Percentual: " + camp.calcularPercentual() + "%");

            camp.receberDoacao(new Doacao(doador, camp, LocalDate.now(), "Valor invalido", -5));
        } catch (ValorInvalidoException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}
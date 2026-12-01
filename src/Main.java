import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;

import dao.CampanhaDAO;
import dao.Conexao;
import dao.DoacaoDAO;
import dao.DoadorDAO;
import dao.InstituicaoDAO;
import model.Campanha;
import model.Doacao;
import model.Doador;
import model.Instituicao;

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

        // Teste DoadorDAO
        DoadorDAO doadorDao = new DoadorDAO();
        Doador novo = new Doador("Joao Teste", "98765432100", "1234",
                                "85977777777", "joao@teste.com", "Rua C, 30");
        System.out.println("Doador inserido? " + doadorDao.inserir(novo));
        System.out.println("Busca: " + doadorDao.buscarPorCpf("98765432100").getNome());
        System.out.println("Total de doadores: " + doadorDao.listar().size());

        // Teste InstituicaoDAO
        InstituicaoDAO instDao = new InstituicaoDAO();
        Instituicao nova = new Instituicao("Instituicao Dois", "11222333000144", "1234",
                                        "Rua D, 40", "inst2@teste.com", "85966666666");
        System.out.println("Instituicao inserida? " + instDao.inserir(nova));
        System.out.println("Busca: " + instDao.buscarPorCnpj("11222333000144").getNome());
        System.out.println("Total de instituicoes: " + instDao.listar().size());
    }
}
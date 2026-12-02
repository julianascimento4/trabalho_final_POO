
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Campanha;
import model.Doacao;
import model.Doador;

public class HistoricoDoacoesDAO {

    public ArrayList<Doacao> listarPorCampanha(String idCampanha) {

        ArrayList<Doacao> lista = new ArrayList<>();

        String sql = "SELECT "
                + "d.id_doacao, d.valor, d.data_doacao, d.descricao, "
                + "p.cpf, p.nome, p.email, p.senha, p.telefone, "
                + "p.rua, p.numero, p.bairro, p.cidade, p.estado, p.cep, "
                + "c.id_campanha, c.titulo "
                + "FROM doacao d "
                + "INNER JOIN doador p ON d.cpf_doador = p.cpf "
                + "INNER JOIN campanha c ON d.id_campanha = c.id_campanha "
                + "WHERE d.id_campanha = ? "
                + "ORDER BY d.data_doacao DESC";

        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, idCampanha);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String endereco = rs.getString("rua") + ", "
                            + rs.getString("numero") + ", "
                            + rs.getString("bairro") + ", "
                            + rs.getString("cidade") + " - "
                            + rs.getString("estado") + ", CEP: "
                            + rs.getString("cep");

                    Doador doador = new Doador(
                            rs.getString("nome"),
                            rs.getString("cpf"),
                            rs.getString("senha"),
                            rs.getString("telefone"),
                            rs.getString("email"),
                            endereco
                    );

                    Campanha campanha = new Campanha();

                    campanha.setIdCampanha(
                            rs.getString("id_campanha"));

                    campanha.setTitulo(
                            rs.getString("titulo"));

                    Doacao doacao = new Doacao(
                            doador,
                            campanha,
                            rs.getDate("data_doacao").toLocalDate(),
                            rs.getString("descricao"),
                            rs.getDouble("valor")
                    );

                    doacao.setId(
                            rs.getString("id_doacao"));

                    lista.add(doacao);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}


package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;

import model.Campanha;
import model.Instituicao;

import enums.SituacaoCampanha;

public class CampanhaDAO {

    // Cadastrar campanha
    public boolean inserir(Campanha c) {

        String sql = "INSERT INTO campanha "
                + "(id_campanha, titulo, descricao, meta_valor, "
                + "situacao, data_inicio, cnpj_instituicao) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getIdCampanha());
            ps.setString(2, c.getTitulo());
            ps.setString(3, c.getDescricao());
            ps.setDouble(4, c.getMetaValor());
            ps.setString(5, c.getSituacao().name());
            ps.setDate(6, Date.valueOf(c.getDataInicio()));
            ps.setString(7, c.getInstituicao().getCnpj());

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }

    // Listar campanhas cadastradas
    public ArrayList<Campanha> listar() {

        ArrayList<Campanha> lista = new ArrayList<>();

        String sql = "SELECT "
                + "c.id_campanha, "
                + "c.titulo, "
                + "c.descricao, "
                + "c.meta_valor, "
                + "c.situacao, "
                + "c.data_inicio, "
                + "i.cnpj, "
                + "i.nome, "
                + "i.senha, "
                + "i.email, "
                + "i.telefone, "
                + "i.rua, "
                + "i.numero, "
                + "i.bairro, "
                + "i.cidade, "
                + "i.estado, "
                + "i.cep "
                + "FROM campanha c "
                + "INNER JOIN instituicao i "
                + "ON c.cnpj_instituicao = i.cnpj";

        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                // Montar instituição
                Instituicao inst = new Instituicao(
                        rs.getString("nome"),
                        rs.getString("cnpj"),
                        rs.getString("senha"),
                        rs.getString("email"),
                        rs.getString("telefone"),
                        rs.getString("rua"),
                        rs.getString("numero"),
                        rs.getString("bairro"),
                        rs.getString("cidade"),
                        rs.getString("estado"),
                        rs.getString("cep")
                );

                // Montar campanha
                Campanha c = new Campanha(
                        rs.getString("id_campanha"),
                        rs.getString("titulo"),
                        rs.getString("descricao"),
                        rs.getDate("data_inicio").toLocalDate(),
                        inst,
                        rs.getDouble("meta_valor")
                );

                c.setSituacao(
                        SituacaoCampanha.valueOf(
                                rs.getString("situacao")
                        )
                );

                lista.add(c);
            }

        } catch (SQLException e) {

            System.err.println(
                    "Erro ao listar campanhas no banco:"
            );

            e.printStackTrace();
        }

        return lista;
    }
}

package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import enums.SituacaoCampanha;
import model.Campanha;

public class CampanhaDAO {

    public boolean inserir(Campanha c) {
        String sql = "INSERT INTO campanha (id_campanha, titulo, descricao, meta_valor, "
                   + "valor_arrecadado, situacao, data_inicio, id_instituicao) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getIdCampanha());
            ps.setString(2, c.getTitulo());
            ps.setString(3, c.getDescricao());
            ps.setDouble(4, c.getMetaValor());
            ps.setDouble(5, c.getValorArrecadado());
            ps.setString(6, c.getSituacao().name());
            ps.setDate(7, Date.valueOf(c.getDataInicio()));
            ps.setInt(8, c.getInstituicao().getIdInstituicao());

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
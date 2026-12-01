package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import model.Campanha;
import model.Instituicao;
import java.util.ArrayList;

import enums.SituacaoCampanha;

public class CampanhaDAO {

    public boolean inserir(Campanha c) {
        String sql = "INSERT INTO campanha (id_campanha, titulo, descricao, meta_valor, "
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

    public ArrayList<Campanha> listar() {

        // Cria lista vazia
        ArrayList<Campanha> lista = new ArrayList<>();

        // Solicita dados ao banco em sql 
        // tabela campanha modelada apenas com o cnpj da instituicao, 
        // como a classe campanha usa "instituicao" como um todo
        // foi feito o uso do join pra trazer todos esse dados.
        String sql = "SELECT c.id_campanha, c.titulo, c.descricao, c.meta_valor, "
                + "c.situacao, c.data_inicio, "
                + "i.cnpj, i.nome, i.email, i.senha, i.telefone, i.endereco "
                + "FROM campanha c JOIN instituicao i "
                + "ON c.cnpj_instituicao = i.cnpj";

        // abrindo conexão com o banco de dados
        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

                // Enquanto ouver linhas na tabela
                while(rs.next()) {

                    // Montagem de objetos
                    Instituicao inst = new Instituicao (
                        rs.getString("nome"),
                        rs.getString("cnpj"),
                        rs.getString("senha"),
                        rs.getString("endereco"),
                        rs.getString("email"),
                        rs.getString("telefone"));
                    
                    Campanha c = new Campanha(
                        rs.getString("id_campanha"),
                        rs.getString("titulo"),
                        rs.getString("descricao"),
                        rs.getDate("data_inicio").toLocalDate(),
                        inst,
                        rs.getDouble("meta_valor"));
                    
                        c.setSituacao(SituacaoCampanha.valueOf(rs.getString("situacao")));

                        lista.add(c);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return lista;
    }
}
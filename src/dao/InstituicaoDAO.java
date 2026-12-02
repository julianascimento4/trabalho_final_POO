
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Instituicao;

public class InstituicaoDAO {

    // Cadastrar instituição
    public boolean inserir(Instituicao i) {

        String sql = "INSERT INTO instituicao "
                + "(cnpj, nome, email, senha, telefone, rua, numero, "
                + "bairro, cidade, estado, cep) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, i.getCnpj());
            ps.setString(2, i.getNome());
            ps.setString(3, i.getEmail());
            ps.setString(4, i.getSenha());
            ps.setString(5, i.getTelefone());
            ps.setString(6, i.getRua());
            ps.setString(7, i.getNumero());
            ps.setString(8, i.getBairro());
            ps.setString(9, i.getCidade());
            ps.setString(10, i.getEstado());
            ps.setString(11, i.getCep());

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Listar instituições
    public ArrayList<Instituicao> listar() {

        ArrayList<Instituicao> lista = new ArrayList<>();

        String sql = "SELECT cnpj, nome, email, senha, telefone, "
                   + "rua, numero, bairro, cidade, estado, cep "
                   + "FROM instituicao";

        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(montar(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Buscar instituição pelo CNPJ
    public Instituicao buscarPorCnpj(String cnpj) {

        String sql = "SELECT cnpj, nome, email, senha, telefone, "
                   + "rua, numero, bairro, cidade, estado, cep "
                   + "FROM instituicao "
                   + "WHERE REGEXP_REPLACE(cnpj, '[^0-9]', '', 'g') = ?";

        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String cnpjLimpo = cnpj.replaceAll("\\D", "");
            ps.setString(1, cnpjLimpo);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return montar(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Transformar registro do banco em objeto Instituicao
    private Instituicao montar(ResultSet rs) throws SQLException {

        return new Instituicao(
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
    }
}

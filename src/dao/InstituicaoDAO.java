package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Instituicao;

public class InstituicaoDAO {
    public boolean inserir(Instituicao i) {
        String sql = "INSERT INTO instituicao (cnpj, nome, email, senha, telefone, endereco) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, i.getCnpj());
                ps.setString(2, i.getNome());
                ps.setString(3, i.getEmail());
                ps.setString(4, i.getSenha());
                ps.setString(5, i.getTelefone());
                ps.setString(6, i.getEndereco());

                ps.executeUpdate();
                return true;

            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
    }

    public ArrayList<Instituicao> listar() {
        ArrayList<Instituicao> lista = new ArrayList<>();
        String sql = "SELECT cnpj, nome, email, senha, telefone, endereco FROM instituicao";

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

    public Instituicao buscarPorCnpj(String cnpj) {
        String sql = "SELECT cnpj, nome, email, senha, telefone, endereco "
                   + "FROM instituicao WHERE cnpj = ?";

        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, cnpj);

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

    private Instituicao montar(ResultSet rs) throws SQLException {
        return new Instituicao(
            rs.getString("nome"), 
            rs.getString("cnpj"), 
            rs.getString("senha"), 
            rs.getString("endereco"), 
            rs.getString("endereco"), 
            rs.getString("telefone"));
    }
}

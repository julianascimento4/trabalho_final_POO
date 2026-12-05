
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Doador;

public class DoadorDAO {

    public boolean inserir(Doador d) {

        String sql = "INSERT INTO doador "
                + "(cpf, nome, email, senha, telefone, rua, numero, "
                + "bairro, cidade, estado, cep) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, d.getCpf());
            ps.setString(2, d.getNome());
            ps.setString(3, d.getEmail());
            ps.setString(4, d.getSenha());
            ps.setString(5, d.getTelefone());
            ps.setString(6, d.getRua());
            ps.setString(7, d.getNumero());
            ps.setString(8, d.getBairro());
            ps.setString(9, d.getCidade());
            ps.setString(10, d.getEstado());
            ps.setString(11, d.getCep());

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public ArrayList<Doador> listar() {

        ArrayList<Doador> lista = new ArrayList<>();

        String sql = "SELECT cpf, nome, email, senha, telefone, "
                   + "rua, numero, bairro, cidade, estado, cep "
                   + "FROM doador";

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

    public Doador buscarPorCpf(String cpf) {

        String sql = "SELECT cpf, nome, email, senha, telefone, "
                   + "rua, numero, bairro, cidade, estado, cep "
                   + "FROM doador "
                   + "WHERE REGEXP_REPLACE(cpf, '[^0-9]', '', 'g') = ?";

        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String cpfLimpo = cpf.replaceAll("\\D", "");
            ps.setString(1, cpfLimpo);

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

    private Doador montar(ResultSet rs) throws SQLException {

        return new Doador(
            rs.getString("nome"),
            rs.getString("cpf"),
            rs.getString("senha"),
            rs.getString("telefone"),
            rs.getString("email"),
            rs.getString("rua"),
            rs.getString("numero"),
            rs.getString("bairro"),
            rs.getString("cidade"),
            rs.getString("estado"),
            rs.getString("cep")
        );
    }
}

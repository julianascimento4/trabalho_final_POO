package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Doador;

public class DoadorDAO {
    
    public boolean inserir(Doador d) {
        String sql = "INSERT INTO doador (cpf, nome, email, senha, telefone, endereco) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, d.getCpf());
            ps.setString(2, d.getNome());
            ps.setString(3, d.getEmail());
            ps.setString(4, d.getSenha());
            ps.setString(5, d.getTelefone());
            ps.setString(6, d.getEndereco());

            ps.executeUpdate();
            return true;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Lê todos os doadores do banco.
    public ArrayList<Doador> listar() {
        ArrayList<Doador> lista = new ArrayList<>();
        String sql = "SELECT cpf, nome, email, senha, telefone, endereco FROM doador";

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

    // Procura um doador pelo CPF, devolve null se ele não existir
    public Doador buscarPorCpf(String cpf) {
        String sql = "SELECT cpf, nome, email, senha, telefone, endereco "
                   + "FROM doador WHERE cpf = ?";

        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, cpf);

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

    // metodo para transformar a linha atual do ResultSet em um objeto Doador.
    // Fica num metodo só pra nçao repetir o mesmo trecho nos dois metodos
    private Doador montar(ResultSet rs) throws SQLException {
        return new Doador(
            rs.getString("nome"),
            rs.getString("cpf"),
            rs.getString("senha"),
            rs.getString("telefone"),
            rs.getString("email"),
            rs.getString("endereco"));
    }
}

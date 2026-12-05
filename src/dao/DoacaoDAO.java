package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Campanha;
import model.Doacao;
import model.Doador;


public class DoacaoDAO {
    public boolean inserir(Doacao d) {
        // Comando sql para buscar informações no banco
        String sql = "INSERT INTO doacao(id_doacao, valor, data_doacao, "
                    + "descricao, cpf_doador, id_campanha) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";
                
        // abre conexão com o banco e fecha quando termina
        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {

                // preenchemento de cada '?' no comando sql
                ps.setString(1, d.getId());
                ps.setDouble(2, d.getValor());
                ps.setDate(3, Date.valueOf(d.getData()));
                ps.setString(4, d.getDescricao());

                // Doacao guarda o Objeto doador e campanha
                // o banco referencia eles apenas com a PK de cada
                ps.setString(5, d.getDoador().getCpf());
                ps.setString(6, d.getCampanha().getIdCampanha());

                ps.executeUpdate();
                return true;

            } catch (SQLException e) { 
                // Se o banco recusar a conexão ou não encontrar
                // as informações, o sistema exibe a mensagem de erro.
                e.printStackTrace();
                return false;   
            }
    }
    
    public ArrayList<Doacao> listarPorCampanha(Campanha camp) {
        ArrayList<Doacao> lista = new ArrayList<>();
    
        String sql = "SELECT d.id_doacao, d.valor, d.data_doacao, d.descricao, "
                   + "p.cpf, p.nome, p.email, p.senha, p.telefone, "
                   + "p.rua, p.numero, p.bairro, p.cidade, p.estado, p.cep "
                   + "FROM doacao d "
                   + "INNER JOIN doador p ON d.cpf_doador = p.cpf "
                   + "WHERE d.id_campanha = ?";
    
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, camp.getIdCampanha());
            
            try (ResultSet rs = ps.executeQuery()) {
            
                while (rs.next()) {
                
                    Doador doador = new Doador(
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
                
                    Doacao d = new Doacao(
                        doador,
                        camp,
                        rs.getDate("data_doacao").toLocalDate(),
                        rs.getString("descricao"),
                        rs.getDouble("valor")
                    );
                
                    // Recupera o ID original da doação no banco.
                    d.setId(rs.getString("id_doacao"));
                
                    lista.add(d);
                }
            }
        
        } catch (SQLException e) {
            System.err.println("Erro ao listar doações da campanha: "
                               + camp.getIdCampanha());
            e.printStackTrace();
        }
    
        return lista;
    }

    
}

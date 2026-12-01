package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import model.Doacao;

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
    
}

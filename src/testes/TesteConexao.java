
package testes;

import java.sql.Connection;
import dao.Conexao;

public class TesteConexao {

    public static void main(String[] args) {

        try (Connection conexao = Conexao.getConexao()) {

            if (conexao != null && !conexao.isClosed()) {
                System.out.println("CONEXÃO COM O BANCO REALIZADA COM SUCESSO!");
            }

        } catch (Exception e) {
            System.out.println("ERRO AO CONECTAR COM O BANCO:");
            e.printStackTrace();
        }
    }
}


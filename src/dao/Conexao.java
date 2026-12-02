package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
	// Para rodar o projeto na maquina,primeiro tenha um banco com o nome "doacoes" no PdAdmin.
	// Substitua os itens URL pelo do seu banco e a senha, pela senha do seu servidor
	// Seguindo esses passos o banco deve conectar ao programa.
	private static final String URL = "jdbc:postgresql://localhost:5432/doacoes";
	private static final String USUARIO = "postgres";
	private static final String SENHA = "Julia2026";
	
	public static Connection getConexao() throws SQLException {
		return DriverManager.getConnection(URL, USUARIO, SENHA);
	}
}

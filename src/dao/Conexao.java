package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
	private static final String URL = "jdbc:postgresql://localhost:5432/doacoes";
	private static final String USUARIO = "postgres";
	private static final String SENHA = "201965";
	
	public static Connection getConexao() throws SQLException {
		return DriverManager.getConnection(URL, USUARIO, SENHA);
	}
}

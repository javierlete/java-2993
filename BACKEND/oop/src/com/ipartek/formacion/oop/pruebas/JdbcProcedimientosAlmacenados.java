package com.ipartek.formacion.oop.pruebas;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcProcedimientosAlmacenados {
	public static void main(String[] args) throws SQLException {
		String url = "jdbc:mysql://localhost:3306/java_2993_amazonia";
		String user = "root";
		String pass = "1234";

		Connection con = DriverManager.getConnection(url, user, pass);
		
		String entrada = "entrada";
		String salida = "salida";
		String entradasalida = "entradasalida";
		
		System.out.printf("Entrada: %s, Salida: %s, Entrada Salida: %s\n", entrada, salida, entradasalida);
		
		CallableStatement cst = con.prepareCall("call parametros(?,?,?)");
		
		cst.setString(1, entrada);
		cst.setString(2, salida);
		cst.setString(3, entradasalida);
		
		cst.executeUpdate();
		
//		entrada = cst.getString(1);
		salida = cst.getString(2);
		entradasalida = cst.getString(3);
		
		System.out.printf("Entrada: %s, Salida: %s, Entrada Salida: %s\n", entrada, salida, entradasalida);
	}
}

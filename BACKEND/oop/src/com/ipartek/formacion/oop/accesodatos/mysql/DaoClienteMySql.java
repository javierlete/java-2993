package com.ipartek.formacion.oop.accesodatos.mysql;

import static com.ipartek.formacion.bibliotecas.accesodatos.Configuracion.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import com.ipartek.formacion.bibliotecas.accesodatos.MapeadorSelect;
import com.ipartek.formacion.oop.accesodatos.DaoCliente;
import com.ipartek.formacion.oop.pojos.Cliente;

public class DaoClienteMySql implements DaoCliente {
//	SINGLETON
//	private DaoClienteMySql() {
//	}
//
//	private static final DaoClienteMySql DAO = new DaoClienteMySql();
//
//	public static DaoClienteMySql getInstancia() {
//		return DAO;
//	}

//	 USO FUERA DE LA CLASE
//	 DaoClienteMySql dao = DaoClienteMySql.getInstancia();

	private static final String SQL_SELECT = "SELECT id, nombre, apellidos, nif FROM clientes";
	private static final String SQL_SELECT_ID = SQL_SELECT + " WHERE id=?";
	private static final String SQL_INSERT = """
			INSERT INTO clientes
			(nombre, apellidos, nif)
			VALUES
			(?,?,?)
			""";
	private static final String SQL_UPDATE = """
			UPDATE clientes
			SET nombre=?,apellidos=?,nif=?
			WHERE id=?
			""";
	private static final String SQL_DELETE = "DELETE FROM clientes WHERE id=?";

	static class MapeadorCliente implements MapeadorSelect<Cliente> {

		@Override
		public Cliente mapear(ResultSet rs) throws SQLException {
			return new Cliente(rs.getLong("id"), rs.getString("nombre"),
					rs.getString("apellidos"), rs.getString("nif"));
		}

	}

	@Override
	public Iterable<Cliente> obtenerTodos() {
		return JDBC.ejecutarConsulta(SQL_SELECT, new MapeadorCliente());
	}

	@Override
	public Optional<Cliente> obtenerPorId(Long id) {
		return JDBC.ejecutarConsultaUno(SQL_SELECT_ID, new MapeadorCliente(), id);
	}

	@Override
	public Cliente insertar(Cliente cliente) {
		cliente.setId(JDBC.ejecutarCambio(SQL_INSERT, cliente.getNombre(),
				cliente.getApellidos(), cliente.getNif()).get());

		return cliente;
	}

	@Override
	public Cliente modificar(Cliente cliente) {
		JDBC.ejecutarCambio(SQL_UPDATE, cliente.getNombre(), cliente.getApellidos(),
				cliente.getNif(), cliente.getId());

		return cliente;
	}

	@Override
	public void borrar(Long id) {
		JDBC.ejecutarCambio(SQL_DELETE, id);
	}

}

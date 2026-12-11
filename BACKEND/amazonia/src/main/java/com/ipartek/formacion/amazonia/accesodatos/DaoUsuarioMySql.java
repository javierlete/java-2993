package com.ipartek.formacion.amazonia.accesodatos;

import java.util.Optional;

import com.ipartek.formacion.amazonia.modelos.Usuario;
import com.ipartek.formacion.bibliotecas.accesodatos.Configuracion;
import com.ipartek.formacion.bibliotecas.accesodatos.JdbcDao;
import com.ipartek.formacion.bibliotecas.accesodatos.MapeadorCambio;
import com.ipartek.formacion.bibliotecas.accesodatos.MapeadorSelect;

public class DaoUsuarioMySql extends JdbcDao<Usuario> implements DaoUsuario {

	private static final MapeadorSelect<Usuario> MAPEADOR_SELECT = rs -> new Usuario(
			rs.getLong("id"), rs.getString("email"), rs.getString("password"));

	private static final MapeadorCambio<Usuario> MAPEADOR_CAMBIO = p -> new Object[] {
			p.getEmail(), p.getPassword(), p.getId() };

	public DaoUsuarioMySql() {
		super(MAPEADOR_SELECT, MAPEADOR_CAMBIO, "usuarios",
				new String[] { "email", "password" });
	}

	@Override
	public Optional<Usuario> obtenerPorEmail(String email) {
		return Configuracion.JDBC.ejecutarConsultaUno(
				"SELECT id, email, password FROM usuarios WHERE email=?", MAPEADOR_SELECT,
				email);
	}

}

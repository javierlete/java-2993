package com.ipartek.formacion.ipartube.logicanegocio;

import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.ipartube.accesodatos.DaoUsuario;
import com.ipartek.formacion.ipartube.entidades.Usuario;

public class AnonimoNegocioImpl implements AnonimoNegocio {
	private static final DaoUsuario DAO_USUARIO = Fabrica.fabricar("dao.usuario");

	@Override
	public Usuario registrarUsuario(Usuario usuario) {
		return DAO_USUARIO.insertar(usuario);
	}

	@Override
	public Usuario iniciarSesion(Usuario usuario) {
		var usuarioEmail = DAO_USUARIO.obtenerPorEmail(usuario.getEmail());

		if (usuarioEmail.isEmpty()
				|| !usuarioEmail.get().getPassword().equals(usuario.getPassword())) {
			return null;
		}
		
		return usuarioEmail.get();
	}

}

package com.ipartek.formacion.ipartube.logicanegocio;

import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.ipartube.accesodatos.DaoCanal;
import com.ipartek.formacion.ipartube.accesodatos.DaoUsuario;
import com.ipartek.formacion.ipartube.accesodatos.DaoVideo;
import com.ipartek.formacion.ipartube.entidades.Canal;
import com.ipartek.formacion.ipartube.entidades.Usuario;
import com.ipartek.formacion.ipartube.entidades.Video;

public class AnonimoNegocioImpl implements AnonimoNegocio {
	private static final DaoUsuario DAO_USUARIO = Fabrica.fabricar("dao.usuario");
	private static final DaoVideo DAO_VIDEO = Fabrica.fabricar("dao.video");
	private static final DaoCanal DAO_CANAL = Fabrica.fabricar("dao.canal");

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

	@Override
	public Iterable<Video> listarVideos() {
		return DAO_VIDEO.obtenerTodos();
	}

	@Override
	public Iterable<Canal> listarCanales() {
		return DAO_CANAL.obtenerTodos();
	}

}

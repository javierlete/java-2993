package com.ipartek.formacion.ipartube.logicanegocio;

import com.ipartek.formacion.ipartube.entidades.Canal;
import com.ipartek.formacion.ipartube.entidades.Usuario;
import com.ipartek.formacion.ipartube.entidades.Video;

public interface AnonimoNegocio {
	Usuario registrarUsuario(Usuario usuario);
	Usuario iniciarSesion(Usuario usuario);
	Iterable<Video> listarVideos();
	Iterable<Canal> listarCanales();
}

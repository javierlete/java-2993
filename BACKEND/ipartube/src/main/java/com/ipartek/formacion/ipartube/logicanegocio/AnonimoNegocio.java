package com.ipartek.formacion.ipartube.logicanegocio;

import com.ipartek.formacion.ipartube.entidades.Usuario;

public interface AnonimoNegocio {
	Usuario registrarUsuario(Usuario usuario);
	Usuario iniciarSesion(Usuario usuario);
}

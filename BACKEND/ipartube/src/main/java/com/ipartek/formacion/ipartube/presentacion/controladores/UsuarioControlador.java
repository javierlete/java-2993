package com.ipartek.formacion.ipartube.presentacion.controladores;

import com.ipartek.formacion.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.bibliotecas.controladores.Ruta;

public class UsuarioControlador {
	@Ruta("/usuario/crear-canal")
	public String crearCanal(ControladorFrontalParametros cfp) {
		return "usuarios/canal-formulario";
	}
}

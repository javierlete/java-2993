package com.ipartek.formacion.ipartube.presentacion.controladores;

import com.ipartek.formacion.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.bibliotecas.controladores.Ruta;
import com.ipartek.formacion.bibliotecas.controladores.TipoMetodo;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.ipartube.entidades.Canal;
import com.ipartek.formacion.ipartube.entidades.Usuario;
import com.ipartek.formacion.ipartube.logicanegocio.UsuarioNegocio;

public class UsuarioControlador {
	@Ruta("/usuario/crear-canal")
	public String crearCanal(ControladorFrontalParametros cfp) {
		return "usuarios/canal-formulario";
	}

	@Ruta(value = "/usuario/crear-canal", metodo = TipoMetodo.POST)
	public String crearCanalPost(ControladorFrontalParametros cfp) {
		var nombre = cfp.getParametro("nombre");
		var descripcion = cfp.getParametro("descripcion");

		var usuario = (Usuario) cfp.sesionEntrada().get("usuario");

		var canal = Canal.builder().nombre(nombre).descripcion(descripcion).usuario(usuario)
				.build();

		var negocio = (UsuarioNegocio) Fabrica.fabricar("negocio.usuario");
		
		negocio.crearCanal(canal);
		
		return "redirect:/index";
	}
}

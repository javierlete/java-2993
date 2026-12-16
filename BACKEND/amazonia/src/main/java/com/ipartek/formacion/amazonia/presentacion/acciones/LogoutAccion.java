package com.ipartek.formacion.amazonia.presentacion.acciones;

import com.ipartek.formacion.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.bibliotecas.controladores.ControladorFrontalServlet;
import com.ipartek.formacion.bibliotecas.controladores.Ruta;

public class LogoutAccion {
	@Ruta("/logout")
	public String logout(ControladorFrontalParametros cfp) {
		// Recoger la información de la petición
		// Convertir los datos que lo necesiten
		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		// Crear modelo para la siguiente vista
		cfp.sesionSalida().put(ControladorFrontalServlet.COMANDO, "logout");
		
		// Mostrar la siguiente vista
		return "redirect:/login";
	}

}

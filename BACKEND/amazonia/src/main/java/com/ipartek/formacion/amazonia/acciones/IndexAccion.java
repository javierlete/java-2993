package com.ipartek.formacion.amazonia.acciones;

import com.ipartek.formacion.amazonia.accesodatos.DaoProducto;
import com.ipartek.formacion.bibliotecas.controladores.Accion;
import com.ipartek.formacion.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;

public class IndexAccion implements Accion {

	@Override
	public String ejecutar(ControladorFrontalParametros cfp) {
		// Recoger la información de la petición
		// Convertir los datos que lo necesiten
		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		DaoProducto dao = Fabrica.fabricar("dao.producto");

		// Crear modelo para la siguiente vista
		cfp.modeloSalida().put("productos", dao.obtenerTodos());

		// Mostrar la siguiente vista
		return "index";
	}

}

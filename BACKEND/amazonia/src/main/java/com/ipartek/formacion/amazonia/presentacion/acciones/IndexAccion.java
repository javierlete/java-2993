package com.ipartek.formacion.amazonia.presentacion.acciones;

import com.ipartek.formacion.amazonia.accesodatos.DaoProducto;
import com.ipartek.formacion.amazonia.modelos.Producto;
import com.ipartek.formacion.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.bibliotecas.controladores.Ruta;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;

public class IndexAccion {

	@Ruta("/")
	public String index(ControladorFrontalParametros cfp) {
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

	@Ruta("/ficha")
	public String ficha(ControladorFrontalParametros cfp) {
		// Recoger la información de la petición
		// Convertir los datos que lo necesiten
		Long id = cfp.getParametroLong("id");
		Integer cantidad = cfp.getParametroInteger("cantidad", 1);

		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		DaoProducto dao = Fabrica.fabricar("dao.producto");
		Producto producto = dao.obtenerPorId(id).get();

		// Crear modelo para la siguiente vista
		cfp.modeloSalida().put("producto", producto);
		cfp.modeloSalida().put("cantidad", cantidad);

		// Mostrar la siguiente vista
		return "ficha";
	}
}

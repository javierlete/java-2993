package com.ipartek.formacion.amazonia.presentacion.acciones;

import java.util.Optional;

import com.ipartek.formacion.amazonia.accesodatos.DaoProducto;
import com.ipartek.formacion.amazonia.modelos.Carrito;
import com.ipartek.formacion.amazonia.modelos.Producto;
import com.ipartek.formacion.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.bibliotecas.controladores.Ruta;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;

public class CarritoAccion {
	@Ruta("/carrito")
	public String carrito(ControladorFrontalParametros cfp) {
		// Recoger la información de la petición
		// Convertir los datos que lo necesiten
		Carrito carrito = (Carrito) cfp.sesionEntrada().get("carrito");

		Long id = cfp.getParametroLong("id");
		Integer cantidad = cfp.getParametroInteger("cantidad", 1);
		String op = cfp.getParametro("op");

		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		if (op != null) {
			switch (op) {
			case "eliminar" -> carrito.eliminar(id);
			case "vaciar" -> cfp.sesionSalida().put("carrito", new Carrito());
			}
		}
		
		if (id != null && cantidad != null) {
			carrito.setCantidad(id, cantidad);
		}

		// Crear modelo para la siguiente vista
		// Mostrar la siguiente vista
		return "carrito";
	}
	
	@Ruta("/carrito/agregar")
	public String agregar(ControladorFrontalParametros cfp) {
		// Recoger la información de la petición
		// Convertir los datos que lo necesiten
		Carrito carrito = (Carrito) cfp.sesionEntrada().get("carrito");

		Long id = cfp.getParametroLong("id");
		Integer cantidad = cfp.getParametroInteger("cantidad", 1);

		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		DaoProducto dao = Fabrica.fabricar("dao.producto");
		Optional<Producto> producto = dao.obtenerPorId(id);

		// Crear modelo para la siguiente vista
		carrito.agregarLinea(producto.get(), cantidad);
		
//		cfp.sesionSalida().put("carrito", carrito);

		// Mostrar la siguiente vista
		return "redirect:/carrito";
	}
}

package com.ipartek.formacion.amazonia.presentacion.acciones;

import java.math.BigDecimal;
import java.util.Optional;

import com.ipartek.formacion.amazonia.accesodatos.DaoProducto;
import com.ipartek.formacion.amazonia.modelos.Producto;
import com.ipartek.formacion.bibliotecas.controladores.ControladorFrontalException;
import com.ipartek.formacion.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.bibliotecas.controladores.Ruta;
import com.ipartek.formacion.bibliotecas.controladores.TipoMetodo;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;

public class AdminProductosAccion {
	@Ruta("/admin/productos")
	public String productos(ControladorFrontalParametros cfp) {
		// Recoger la información de la petición
		// Convertir los datos que lo necesiten
		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		DaoProducto dao = Fabrica.fabricar("dao.producto");
		Iterable<Producto> productos = dao.obtenerTodos();

		// Crear modelo para la siguiente vista
		cfp.modeloSalida().put("productos", productos);

		// Mostrar la siguiente vista
		return "admin/productos/index";
	}

	@Ruta("/admin/productos/formulario")
	public String formularioProductos(ControladorFrontalParametros cfp) {
		// Recoger la información de la petición
		// Convertir los datos que lo necesiten
		Long id = cfp.getParametroLong("id");

		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		if (id != null) {
			DaoProducto dao = Fabrica.fabricar("dao.producto");
			Optional<Producto> producto = dao.obtenerPorId(id);

			// Crear modelo para la siguiente vista
			if (producto.isEmpty()) {
				throw new ControladorFrontalException(
						"No se ha encontrado ningún producto con el id " + id);
			}

			cfp.modeloSalida().put("producto", producto.get());
		}

		// Mostrar la siguiente vista
		return "/admin/productos/formulario";
	}

	@Ruta(value = "/admin/productos/formulario", metodo = TipoMetodo.POST)
	public String formularioProductosPost(ControladorFrontalParametros cfp) {
		// Recoger la información de la petición
		// Convertir los datos que lo necesiten
		Long id = cfp.getParametroLong("id");
		String nombre = cfp.getParametro("nombre");
		BigDecimal precio = cfp.getParametroBigDecimal("precio");

		// Crear modelos basados en esos datos
		Producto producto = new Producto(id, nombre, precio);

		// Ejecutar la lógica de negocio
		DaoProducto dao = Fabrica.fabricar("dao.producto");

		if (id == null) {
			dao.insertar(producto);
		} else {
			dao.modificar(producto);
		}

		// Crear modelo para la siguiente vista
		// Mostrar la siguiente vista
		return "redirect:/admin/productos";
	}

	@Ruta("/admin/productos/borrar")
	public String borrarProducto(ControladorFrontalParametros cfp) {
		// Recoger la información de la petición
		// Convertir los datos que lo necesiten
		Long id = cfp.getParametroLong("id");

		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		DaoProducto dao = Fabrica.fabricar("dao.producto");
		dao.borrar(id);

		// Crear modelo para la siguiente vista
		// Mostrar la siguiente vista
		return "redirect:/admin/productos";
	}
}

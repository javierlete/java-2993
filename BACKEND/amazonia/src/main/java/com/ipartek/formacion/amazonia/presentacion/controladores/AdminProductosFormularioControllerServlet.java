package com.ipartek.formacion.amazonia.presentacion.controladores;

import java.io.IOException;
import java.math.BigDecimal;

import com.ipartek.formacion.amazonia.accesodatos.DaoProducto;
import com.ipartek.formacion.amazonia.modelos.Producto;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/productos/formulario")
public class AdminProductosFormularioControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Recoger la información de la petición
		String sId = request.getParameter("id");

		// Convertir los datos que lo necesiten
		Long id = sId == null ? null : Long.parseLong(sId);

		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		if (id != null) {
			DaoProducto dao = Fabrica.fabricar("dao.producto");
			Producto producto = dao.obtenerPorId(id).orElse(null);

			// Crear modelo para la siguiente vista
			request.setAttribute("producto", producto);
		}

		// Mostrar la siguiente vista
		request.getRequestDispatcher("/WEB-INF/vistas/admin/productos/formulario.jsp")
				.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Recoger la información de la petición
		String sId = request.getParameter("id");
		String nombre = request.getParameter("nombre");
		String sPrecio = request.getParameter("precio");

		// Convertir los datos que lo necesiten
		Long id = sId.isBlank() ? null : Long.parseLong(sId);
		BigDecimal precio = new BigDecimal(sPrecio);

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
		response.sendRedirect(request.getContextPath() + "/admin/productos");
	}
}

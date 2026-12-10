package com.ipartek.formacion.amazonia.presentacion.controladores;

import java.io.IOException;

import com.ipartek.formacion.amazonia.accesodatos.DaoProducto;
import com.ipartek.formacion.amazonia.modelos.Producto;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/productos")
public class AdminProductosControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Recoger la información de la petición
		// Convertir los datos que lo necesiten
		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		DaoProducto dao = Fabrica.fabricar("dao.producto");
		Iterable<Producto> productos = dao.obtenerTodos();

		// Crear modelo para la siguiente vista
		request.setAttribute("productos", productos);

		// Mostrar la siguiente vista
		request.getRequestDispatcher("/WEB-INF/vistas/admin/productos/index.jsp")
				.forward(request, response);
	}
}

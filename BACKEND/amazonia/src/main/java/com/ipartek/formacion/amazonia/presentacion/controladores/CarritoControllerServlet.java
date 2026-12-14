package com.ipartek.formacion.amazonia.presentacion.controladores;

import java.io.IOException;

import com.ipartek.formacion.amazonia.modelos.Carrito;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/carrito")
public class CarritoControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Recoger la información de la petición
		Carrito carrito = (Carrito) request.getSession().getAttribute("carrito");

		String sId = request.getParameter("id");
		String sCantidad = request.getParameter("cantidad");
		String op = request.getParameter("op");

		// Convertir los datos que lo necesiten
		Long id = sId == null ? null : Long.parseLong(sId);
		Integer cantidad = sCantidad == null ? null : Integer.parseInt(sCantidad);

		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		if (op != null) {
			switch (op) {
			case "eliminar" -> carrito.eliminar(id);
			case "vaciar" -> request.getSession().setAttribute("carrito", new Carrito());
			}
		}
		
		if (id != null && cantidad != null) {
			carrito.setCantidad(id, cantidad);
		}

		// Crear modelo para la siguiente vista
		// Mostrar la siguiente vista
		request.getRequestDispatcher("/WEB-INF/vistas/carrito.jsp").forward(request, response);
	}
}

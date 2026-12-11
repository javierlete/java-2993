package com.ipartek.formacion.amazonia.presentacion.controladores;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ipartek.formacion.amazonia.accesodatos.DaoProducto;
import com.ipartek.formacion.amazonia.modelos.Producto;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/carrito/agregar")
public class AgregarCarritoControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Recoger la información de la petición
		HttpSession session = request.getSession();
		
		@SuppressWarnings("unchecked")
		List<Producto> carrito = (List<Producto>) session.getAttribute("carrito");
		
		String sId = request.getParameter("id");
		
		// Convertir los datos que lo necesiten
		Long id = Long.parseLong(sId);
		
		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		DaoProducto dao = Fabrica.fabricar("dao.producto");
		Optional<Producto> producto = dao.obtenerPorId(id);
		
		// Crear modelo para la siguiente vista
		if(carrito == null) {
			carrito = new ArrayList<>();
			session.setAttribute("carrito", carrito);
		}
		
		carrito.add(producto.get());
		
		// Mostrar la siguiente vista
		response.sendRedirect(request.getContextPath() + "/carrito");
	}
}

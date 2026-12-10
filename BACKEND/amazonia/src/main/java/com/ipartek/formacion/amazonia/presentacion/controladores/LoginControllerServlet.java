package com.ipartek.formacion.amazonia.presentacion.controladores;

import java.io.IOException;

import com.ipartek.formacion.amazonia.modelos.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Recoger la información de la petición
		// Convertir los datos que lo necesiten
		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		// Crear modelo para la siguiente vista
		// Mostrar la siguiente vista
		request.getRequestDispatcher("/WEB-INF/vistas/login.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Recoger la información de la petición
		String email = request.getParameter("email");
		String password = request.getParameter("password");

		// Convertir los datos que lo necesiten
		// Crear modelos basados en esos datos
		Usuario usuario = new Usuario(null, email, password);

		// Ejecutar la lógica de negocio
		if ("javier@email.net".equals(usuario.getEmail())
				&& "javier".equals(usuario.getPassword())) {
			// Crear modelo para la siguiente vista
			request.getSession().setAttribute("usuario", usuario);
			
			// Mostrar la siguiente vista
			response.sendRedirect(request.getContextPath() + "/admin/productos");
		} else {
			// Crear modelo para la siguiente vista
			// Mostrar la siguiente vista
			response.sendRedirect(request.getContextPath() + "/login");
		}
	}
}

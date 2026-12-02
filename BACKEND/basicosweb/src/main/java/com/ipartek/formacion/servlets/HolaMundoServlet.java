package com.ipartek.formacion.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/hola")
public class HolaMundoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String nombre = request.getParameter("nombre");

		response.setContentType("text/html");
		response.getWriter().printf("""
				<!DOCTYPE html>
				<html>
				<head>
					<meta charset="UTF-8">
					<title>Prueba</title>
				</head>
				<body>
					<h1>Hola %s</h1>
				</body>
				</html>
				""", nombre == null ? "desconocido" : nombre.toUpperCase());
	}
}

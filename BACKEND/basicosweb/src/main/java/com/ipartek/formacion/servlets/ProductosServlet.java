package com.ipartek.formacion.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.oop.accesodatos.DaoProducto;
import com.ipartek.formacion.oop.pojos.Producto;

@WebServlet("/productos")
public class ProductosServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		DaoProducto dao = Fabrica.fabricar("dao.producto");
		
		StringBuffer sb = new StringBuffer();
		
		for(Producto producto: dao.obtenerTodos()) {
			sb.append(String.format("<li>%s</li>", producto.getNombre()));
		}

		response.getWriter().printf("""
				<!DOCTYPE html>
				<html>
				<head>
					<meta charset="UTF-8">
					<title>Prueba</title>
				</head>
				<body>
					<ul>
						%s
					</ul>
				</body>
				</html>
				""", sb);
		
	}
}
	

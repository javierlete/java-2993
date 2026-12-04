package com.ipartek.formacion.controladores;

import java.io.IOException;

import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.oop.accesodatos.DaoCliente;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/clientes/borrar")
public class ClientesBorrarServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Recoger la información de la petición
		String sId = request.getParameter("id");
		
		// Convertir los datos que lo necesiten
		Long id = Long.parseLong(sId);
		
		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		DaoCliente dao = Fabrica.fabricar("dao.cliente");
		dao.borrar(id);
		
		// Crear modelo para la siguiente vista
		// Mostrar la siguiente vista
		response.sendRedirect("../clientes");
	}
}

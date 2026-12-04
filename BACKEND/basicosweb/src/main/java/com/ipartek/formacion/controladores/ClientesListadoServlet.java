package com.ipartek.formacion.controladores;

import java.io.IOException;

import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.oop.accesodatos.DaoCliente;
import com.ipartek.formacion.oop.pojos.Cliente;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/clientes")
public class ClientesListadoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Recoger la información de la petición
		// Convertir los datos que lo necesiten
		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		DaoCliente dao = Fabrica.fabricar("dao.cliente");
		Iterable<Cliente> clientes = dao.obtenerTodos();

		// Crear modelo para la siguiente vista
		request.setAttribute("clientes", clientes);

		// Mostrar la siguiente vista
		request.getRequestDispatcher("/admin/clientes-listado.jsp").forward(request, response);
	}
}

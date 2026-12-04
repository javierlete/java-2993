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

@WebServlet("/admin/clientes/formulario")
public class ClientesFormularioServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Recoger la información de la petición
		String sId = request.getParameter("id");

		// Convertir los datos que lo necesiten
		Long id = sId == null ? null : Long.parseLong(sId);

		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		DaoCliente dao = Fabrica.fabricar("dao.cliente");

		Cliente cliente = null;

		if (id != null) {
			cliente = dao.obtenerPorId(id).orElse(null);
		}

		// Crear modelo para la siguiente vista
		request.setAttribute("cliente", cliente);

		// Mostrar la siguiente vista
		request.getRequestDispatcher("/admin/clientes-formulario.jsp").forward(request,
				response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Recoger la información de la petición
		String sId = request.getParameter("id");
		String nombre = request.getParameter("nombre");
		String apellidos = request.getParameter("apellidos");
		String nif = request.getParameter("nif");

		// Convertir los datos que lo necesiten
		Long id = sId.isBlank() ? null : Long.parseLong(sId);
		
		// Crear modelos basados en esos datos
		Cliente cliente = new Cliente(id, nombre, apellidos, nif);

		// Ejecutar la lógica de negocio
		DaoCliente dao = Fabrica.fabricar("dao.cliente");

		if (id == null) {
			dao.insertar(cliente);
		} else {
			dao.modificar(cliente);
		}

		// Crear modelo para la siguiente vista
		// Mostrar la siguiente vista
		response.sendRedirect("../clientes");
	}
}

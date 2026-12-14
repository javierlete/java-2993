package com.ipartek.formacion.bibliotecas.controladores;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Properties;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cf/*")
public class ControladorFrontalServlet extends HttpServlet {

	private static final long serialVersionUID = -8718155911633744699L;

	private Properties props = new Properties();

	public ControladorFrontalServlet() {
		try {
			props.load(ControladorFrontalServlet.class.getClassLoader()
					.getResourceAsStream("ipartek.properties"));
		} catch (IOException e) {
			throw new ControladorFrontalException("No se ha podido cargar la configuración", e);
		}
	}

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Recoger la información de la petición
		HttpSession session = request.getSession();
		Enumeration<String> claves = session.getAttributeNames();

		String pathInfo = request.getPathInfo() == null ? "/" : request.getPathInfo();

		// Convertir los datos que lo necesiten
		Map<String, Object> sesion = new HashMap<>();

		while (claves.hasMoreElements()) {
			String clave = claves.nextElement();
			sesion.put(clave, session.getAttribute(clave));
		}

		Map<String, String[]> parametros = request.getParameterMap();

		Map<String, Object> modeloVista = new HashMap<>();
		Map<String, Object> sesionSalida = new HashMap<>();

		// Crear modelos basados en esos datos
		ControladorFrontalParametros cfp = new ControladorFrontalParametros(parametros, sesion,
				modeloVista, sesionSalida);

		// Ejecutar la lógica de negocio
		String accionTexto = props.getProperty(pathInfo);

		Accion accion;
		try {
			Class<?> clase = Class.forName(accionTexto);
			Constructor<?> constructor = clase.getDeclaredConstructor();
			accion = (Accion) constructor.newInstance();
		} catch (Exception e) {
			throw new ControladorFrontalException("Ha habido un problema al buscar la acción /"
					+ pathInfo + " dondo como resultado la clase " + accionTexto, e);
		}

		String rutaJsp = accion.ejecutar(cfp);

		// Crear modelo para la siguiente vista
		for (Entry<String, Object> par : modeloVista.entrySet()) {
			request.setAttribute(par.getKey(), par.getValue());
		}

		for (Entry<String, Object> par : sesionSalida.entrySet()) {
			session.setAttribute(par.getKey(), par.getValue());
		}

		// Mostrar la siguiente vista
		request.getRequestDispatcher("/WEB-INF/vistas/" + rutaJsp + ".jsp").forward(request,
				response);
	}
}

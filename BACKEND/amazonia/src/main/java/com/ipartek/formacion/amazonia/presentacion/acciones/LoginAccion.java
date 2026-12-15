package com.ipartek.formacion.amazonia.presentacion.acciones;

import java.util.Optional;

import com.ipartek.formacion.amazonia.accesodatos.DaoUsuario;
import com.ipartek.formacion.amazonia.modelos.Usuario;
import com.ipartek.formacion.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.bibliotecas.controladores.Ruta;
import com.ipartek.formacion.bibliotecas.controladores.TipoMetodo;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;

public class LoginAccion {
	@Ruta("/login")
	public String login(ControladorFrontalParametros cfp) {
		return "login";
	}

	@Ruta(value = "/login", metodo = TipoMetodo.POST)
	public String loginPost(ControladorFrontalParametros cfp) {
		// Recoger la información de la petición
		String email = cfp.getParametro("email");
		String password = cfp.getParametro("password");

		// Convertir los datos que lo necesiten
		// Crear modelos basados en esos datos
		Usuario usuarioForm = new Usuario(null, email, password);

		// Ejecutar la lógica de negocio
		DaoUsuario dao = Fabrica.fabricar("dao.usuario");

		Optional<Usuario> usuarioPorEmail = dao.obtenerPorEmail(usuarioForm.getEmail());

		if (usuarioPorEmail.isPresent()
				&& usuarioPorEmail.get().getPassword().equals(usuarioForm.getPassword())) {
			// Crear modelo para la siguiente vista
			cfp.sesionSalida().put("usuario", usuarioPorEmail.get());

			// Mostrar la siguiente vista
			return "redirect:/admin/productos";
		} else {
			// Crear modelo para la siguiente vista
			// Mostrar la siguiente vista
			return "redirect:/login";
		}
	}

}

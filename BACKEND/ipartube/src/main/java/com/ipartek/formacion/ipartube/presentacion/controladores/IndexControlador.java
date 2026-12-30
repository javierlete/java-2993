package com.ipartek.formacion.ipartube.presentacion.controladores;

import com.ipartek.formacion.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.bibliotecas.controladores.Ruta;
import com.ipartek.formacion.bibliotecas.controladores.TipoMetodo;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.ipartube.entidades.Rol;
import com.ipartek.formacion.ipartube.entidades.Usuario;
import com.ipartek.formacion.ipartube.logicanegocio.AnonimoNegocio;

public class IndexControlador {
	private static final AnonimoNegocio ANONIMO_NEGOCIO = Fabrica.fabricar("negocio.anonimo");

	@Ruta("/index")
	public String raiz(ControladorFrontalParametros cfp) {
		var videos = ANONIMO_NEGOCIO.listarVideos();
		var canales = ANONIMO_NEGOCIO.listarCanales();

		cfp.modeloSalida().put("videos", videos);
		cfp.modeloSalida().put("canales", canales);

		return "index";
	}

	@Ruta("/registro")
	public String registro(ControladorFrontalParametros cfp) {
		return "registro";
	}

	@Ruta(value = "/registro", metodo = TipoMetodo.POST)
	public String registroPost(ControladorFrontalParametros cfp) {
		// 1. Recoger la información de la petición
		var nombre = cfp.getParametro("nombre");
		var email = cfp.getParametro("email");
		var password = cfp.getParametro("password");

		// 2. Convertir
		// 3. Crear objetos
		var usuario = Usuario.builder().nombre(nombre).email(email).password(password)
				.rol(Rol.builder().id(2L).build()).build();
		
		// 4. Ejecutar lógica de negocio
		var negocio = (AnonimoNegocio) Fabrica.fabricar("negocio.anonimo");
		
		negocio.registrarUsuario(usuario);
		
		// 5. Preparar modelo para siguiente vista
		// 6. Saltar a la siguiente vista
		return "redirect:/index";
	}
	
	@Ruta("/login")
	public String login(ControladorFrontalParametros cfp) {
		return "login";
	}

	@Ruta(value = "/login", metodo = TipoMetodo.POST)
	public String loginPost(ControladorFrontalParametros cfp) {
		// 1. Recoger la información de la petición
		var email = cfp.getParametro("email");
		var password = cfp.getParametro("password");

		// 2. Convertir
		// 3. Crear objetos
		var usuario = Usuario.builder().email(email).password(password).build();
		
		// 4. Ejecutar lógica de negocio
		var negocio = (AnonimoNegocio) Fabrica.fabricar("negocio.anonimo");
		
		var usuarioLogueado = negocio.iniciarSesion(usuario);
		
		if (usuarioLogueado == null) {
			// 5. Preparar modelo para siguiente vista
			// 6. Saltar a la siguiente vista
			return "redirect:/login";
		}

		// 5. Preparar modelo para siguiente vista
		cfp.sesionSalida().put("usuario", usuarioLogueado);

		// 6. Saltar a la siguiente vista
		return "redirect:/index";
	}
	
	@Ruta("/logout")
	public String logout(ControladorFrontalParametros cfp) {
		cfp.sesionSalida().put("@comando", "logout");
		
		return "redirect:/index";
	}
}

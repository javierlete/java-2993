package com.ipartek.formacion.ipartube.pruebas;

import com.ipartek.formacion.ipartube.entidades.Rol;
import com.ipartek.formacion.ipartube.entidades.Usuario;

public class LombokPruebas {
	public static void main(String[] args) {
		var admin = Rol.builder().nombre("ADMINISTRADOR")
				.descripcion("Administradores de IparTube").build();
		var usuario = Rol.builder().nombre("USUARIO").build();

		System.out.println(admin);
		System.out.println(usuario);

		var javier = Usuario.builder().nombre("Javier").email("javier@email.net")
				.password("javier").rol(admin).build();
		var pepe = Usuario.builder().nombre("Pepe").email("pepe@email.net").password("pepe")
				.rol(usuario).build();
		
		System.out.println(javier);
		System.out.println(pepe);

	}
}

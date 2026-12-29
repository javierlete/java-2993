package com.ipartek.formacion.ipartube.pruebas;

import com.ipartek.formacion.ipartube.accesodatos.DaoRolJpa;
import com.ipartek.formacion.ipartube.accesodatos.DaoUsuarioJpa;
import com.ipartek.formacion.ipartube.entidades.Rol;
import com.ipartek.formacion.ipartube.entidades.Usuario;

public class DaoUsuarioPruebas {
	public static void main(String[] args) {
		var daoRol = new DaoRolJpa();
		var daoUsuario = new DaoUsuarioJpa();

		var adminRol = daoRol.insertar(Rol.builder().nombre("ADMIN").build());
		var usuarioRol = daoRol.insertar(Rol.builder().nombre("USER").build());

		var javier = daoUsuario.insertar(Usuario.builder().nombre("Javier")
				.email("javier@email.net").password("javier").rol(adminRol).build());
		daoUsuario.insertar(Usuario.builder().nombre("Pepe").email("pepe@email.net")
				.password("pepe").rol(usuarioRol).build());
		daoUsuario.insertar(Usuario.builder().nombre("Juan").email("juan@email.net")
				.password("juan").rol(usuarioRol).build());

		System.out.println(javier);

		Iterable<Usuario> usuarios = daoUsuario.obtenerTodos();
		
		System.out.println("LISTADO");
		
		for (var usuario : usuarios) {
			System.out.println(usuario);
		}
		
		var usuariosRol = daoRol.obtenerPorId(2L).get();
		
		System.out.println("Usuarios por getUsuarios()");
		System.out.println(usuariosRol.getUsuarios());
		
		System.out.println("Usuarios por ID Rol");
		System.out.println(daoUsuario.obtenerPorIdRol(2L));
	}
}

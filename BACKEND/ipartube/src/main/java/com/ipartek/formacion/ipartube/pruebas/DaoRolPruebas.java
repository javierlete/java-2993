package com.ipartek.formacion.ipartube.pruebas;

import com.ipartek.formacion.ipartube.accesodatos.DaoRolJpa;
import com.ipartek.formacion.ipartube.entidades.Rol;

public class DaoRolPruebas {
	public static void main(String[] args) {
		var dao = new DaoRolJpa();

		var administradores = dao.insertar(Rol.builder().nombre("ADMINISTRADORES").build());
		var usuarios = dao.insertar(Rol.builder().nombre("USUARIOS").build());
		var visitas = dao.insertar(Rol.builder().nombre("VISITAS").build());

		System.out.printf("%s, %s, %s\n", administradores, usuarios, visitas);

		for (var rol : dao.obtenerTodos()) {
			System.out.println(rol);
		}

		dao.modificar(Rol.builder().id(3L).nombre("Visitas")
				.descripcion("Visitas del sitio web").build());
		
		System.out.println(dao.obtenerPorId(3L));
		
		dao.borrar(2L);
		
		for (var rol : dao.obtenerTodos()) {
			System.out.println(rol);
		}
		
	}
}

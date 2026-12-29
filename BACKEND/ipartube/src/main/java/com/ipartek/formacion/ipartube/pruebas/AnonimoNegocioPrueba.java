package com.ipartek.formacion.ipartube.pruebas;

import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.ipartube.accesodatos.DaoRol;
import com.ipartek.formacion.ipartube.entidades.Rol;
import com.ipartek.formacion.ipartube.entidades.Usuario;
import com.ipartek.formacion.ipartube.logicanegocio.AnonimoNegocio;

public class AnonimoNegocioPrueba {
	public static void main(String[] args) {
		var dao = (DaoRol) Fabrica.fabricar("dao.rol");
		var negocio = (AnonimoNegocio) Fabrica.fabricar("negocio.anonimo");

		dao.insertar(Rol.builder().nombre("ADMIN").build());

		negocio.registrarUsuario(Usuario.builder().nombre("Javier").email("javier@email.net")
				.password("javier").rol(Rol.builder().id(1L).build()).build());

		System.out.println(negocio.iniciarSesion(
				Usuario.builder().email("javier@email.net").password("asdfasdf").build()));

		System.out.println(negocio.iniciarSesion(
				Usuario.builder().email("javier@email.net").password("javier").build()));
	}
}

package com.ipartek.formacion.ipartube.pruebas;

import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.ipartube.accesodatos.DaoCanal;
import com.ipartek.formacion.ipartube.accesodatos.DaoRol;
import com.ipartek.formacion.ipartube.accesodatos.DaoVideo;
import com.ipartek.formacion.ipartube.entidades.Canal;
import com.ipartek.formacion.ipartube.entidades.Rol;
import com.ipartek.formacion.ipartube.entidades.Usuario;
import com.ipartek.formacion.ipartube.entidades.Video;
import com.ipartek.formacion.ipartube.logicanegocio.AnonimoNegocio;

public class AnonimoNegocioPrueba {
	public static void main(String[] args) {
		var daoRol = (DaoRol) Fabrica.fabricar("dao.rol");
		var daoVideo = (DaoVideo) Fabrica.fabricar("dao.video");
		var daoCanal = (DaoCanal) Fabrica.fabricar("dao.canal");

		var negocio = (AnonimoNegocio) Fabrica.fabricar("negocio.anonimo");

		daoRol.insertar(Rol.builder().nombre("ADMIN").build());
		daoRol.insertar(Rol.builder().nombre("USER").build());

		var javier = negocio
				.registrarUsuario(Usuario.builder().nombre("Javier").email("javier@email.net")
						.password("javier").rol(Rol.builder().id(1L).build()).build());

		System.out.println(negocio.iniciarSesion(
				Usuario.builder().email("javier@email.net").password("asdfasdf").build()));

		System.out.println(negocio.iniciarSesion(
				Usuario.builder().email("javier@email.net").password("javier").build()));

		var general = daoCanal
				.insertar(Canal.builder().nombre("General").usuario(javier).build());
		daoVideo.insertar(Video.builder().titulo("Treasure")
				.url("https://www.youtube.com/embed/nPvuNsRccVw").canal(general).build());
		daoVideo.insertar(Video.builder().titulo("Smoke On The Water")
				.url("https://www.youtube.com/embed/Q2FzZSBD5LE").canal(general).build());

		for (var video : negocio.listarVideos()) {
			System.out.println(video);
		}
	}
}

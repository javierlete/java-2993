package com.ipartek.formacion.ipartube.presentacion.controladores;

import com.ipartek.formacion.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.bibliotecas.controladores.Ruta;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.ipartube.logicanegocio.AnonimoNegocio;

public class IndexControlador {
	private static final AnonimoNegocio ANONIMO_NEGOCIO = Fabrica.fabricar("negocio.anonimo");
	
	@Ruta("/index")
	public String raiz(ControladorFrontalParametros cfp) {
		var videos = ANONIMO_NEGOCIO.listarVideos();
		
		cfp.modeloSalida().put("videos", videos);
		
		return "index";
	}
}

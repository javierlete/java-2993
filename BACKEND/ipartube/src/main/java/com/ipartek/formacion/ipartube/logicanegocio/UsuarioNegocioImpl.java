package com.ipartek.formacion.ipartube.logicanegocio;

import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.ipartube.accesodatos.DaoCanal;
import com.ipartek.formacion.ipartube.entidades.Canal;

public class UsuarioNegocioImpl implements UsuarioNegocio {
	private static final DaoCanal DAO_CANAL = Fabrica.fabricar("dao.canal");
	
	@Override
	public Canal crearCanal(Canal canal) {
		return DAO_CANAL.insertar(canal);
	}

}

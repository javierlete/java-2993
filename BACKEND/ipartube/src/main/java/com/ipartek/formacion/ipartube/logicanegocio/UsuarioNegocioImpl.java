package com.ipartek.formacion.ipartube.logicanegocio;

import com.ipartek.formacion.ipartube.entidades.Canal;

public class UsuarioNegocioImpl implements UsuarioNegocio {

	@Override
	public Canal crearCanal(Canal canal) {
		System.out.println("UsuarioNegocioImpl: Crear canal: " + canal);
		
		return canal;
	}

}

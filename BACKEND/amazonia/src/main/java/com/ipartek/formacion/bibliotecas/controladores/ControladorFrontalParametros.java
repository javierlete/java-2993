package com.ipartek.formacion.bibliotecas.controladores;

import java.util.Map;

public record ControladorFrontalParametros(Map<String, String[]> parametros,
		Map<String, Object> sesionEntrada, Map<String, Object> modeloSalida,
		Map<String, Object> sesionSalida) {

	public String getParametro(String clave) {
		String[] datos = parametros.get(clave);

		if (datos == null) {
			return null;
		}

		return datos[0];
	}
	
	public Long getParametroLong(String clave) {
		String parametro = getParametro(clave);
		
		return parametro == null ? null : Long.parseLong(parametro);
	}

	public Integer getParametroInteger(String clave) {
		String parametro = getParametro(clave);

		return parametro == null ? null : Integer.parseInt(parametro);
	}

	public Integer getParametroInteger(String clave, Integer valorPorDefecto) {
		String parametro = getParametro(clave);
		
		return parametro == null ? valorPorDefecto : Integer.parseInt(parametro);
	}
}

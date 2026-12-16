package com.ipartek.formacion.bibliotecas.fabrica;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class Fabrica {
	private static final Map<String, Object> objetos = new HashMap<>();
	private static final Properties props = new Properties();
	static {
		try {
			props.load(Fabrica.class.getClassLoader().getResourceAsStream("ipartek.properties"));
		} catch (IOException e) {
			throw new FabricaException("Error al leer el fichero de configuración", e);
		}

	}

	@SuppressWarnings("unchecked")
	public static <T> T fabricar(String identificador) {
		try {
			if (objetos.containsKey(identificador)) {
				return (T) objetos.get(identificador);
			}

			String nombreClase = props.getProperty(identificador);

			if(nombreClase == null) {
				throw new FabricaException("No se ha encontrado el identificador " + identificador);
			}
			
			Class<T> clase = (Class<T>) Class.forName(nombreClase);
			Constructor<T> constructor = clase.getDeclaredConstructor();

			T objeto = constructor.newInstance();

			objetos.put(identificador, objeto);

			return objeto;
		} catch (ClassNotFoundException | NoSuchMethodException | InstantiationException
				| IllegalAccessException | IllegalArgumentException
				| InvocationTargetException e) {
			throw new FabricaException("No se ha podido crear el objeto " + identificador, e);
		}
	}
}

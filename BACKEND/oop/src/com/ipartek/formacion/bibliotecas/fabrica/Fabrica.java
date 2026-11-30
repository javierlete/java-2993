package com.ipartek.formacion.bibliotecas.fabrica;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Properties;

public class Fabrica {
	private static final Properties props = new Properties();
	static {
		try {
			props.load(Fabrica.class.getClassLoader().getResourceAsStream("oop.properties"));
		} catch (IOException e) {
			throw new FabricaException("Error al leer el fichero de configuración", e);
		}

	}

	public static <T> T fabricar(String identificador) {
		try {
			String nombreClase = props.getProperty(identificador);

			@SuppressWarnings("unchecked")
			Class<T> clase = (Class<T>) Class.forName(nombreClase);
			Constructor<T> constructor = clase.getDeclaredConstructor();

			return constructor.newInstance();
		} catch (ClassNotFoundException | NoSuchMethodException | InstantiationException
				| IllegalAccessException | IllegalArgumentException
				| InvocationTargetException e) {
			throw new FabricaException("No se ha podido crear el objeto " + identificador, e);
		}
	}
}

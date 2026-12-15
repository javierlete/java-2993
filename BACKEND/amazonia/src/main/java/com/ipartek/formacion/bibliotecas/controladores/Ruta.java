package com.ipartek.formacion.bibliotecas.controladores;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Ruta {
	String value();
	
	TipoMetodo metodo() default TipoMetodo.GET;
}

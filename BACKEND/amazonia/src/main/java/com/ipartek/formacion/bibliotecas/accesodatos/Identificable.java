package com.ipartek.formacion.bibliotecas.accesodatos;

public interface Identificable<T> {
	void setId(T id);
	T getId();
}

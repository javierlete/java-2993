package com.ipartek.formacion.bibliotecas.accesodatos;

public interface MapeadorCambio<T> {
	Object[] mapear(T objeto);
}

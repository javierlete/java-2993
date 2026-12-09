package com.ipartek.formacion.bibliotecas.accesodatos;

import java.sql.ResultSet;
import java.sql.SQLException;

public interface MapeadorSelect<T> {
	T mapear(ResultSet rs) throws SQLException;
}

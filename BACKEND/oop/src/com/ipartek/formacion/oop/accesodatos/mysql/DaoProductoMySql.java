package com.ipartek.formacion.oop.accesodatos.mysql;

import com.ipartek.formacion.bibliotecas.accesodatos.JdbcDao;
import com.ipartek.formacion.oop.accesodatos.DaoProducto;
import com.ipartek.formacion.oop.pojos.Producto;

public class DaoProductoMySql extends JdbcDao<Producto> implements DaoProducto {

	public DaoProductoMySql() {
		super(rs -> new Producto(rs.getLong("id"), rs.getString("nombre"),
				rs.getBigDecimal("precio")),

				p -> new Object[] { p.getNombre(), p.getPrecio(), p.getId() },

				"productos", new String[] { "nombre", "precio" });
	}
}

package com.ipartek.formacion.amazonia.accesodatos;

import com.ipartek.formacion.amazonia.modelos.Producto;
import com.ipartek.formacion.bibliotecas.accesodatos.JdbcDao;

public class DaoProductoMySql extends JdbcDao<Producto> implements DaoProducto {

	public DaoProductoMySql() {
		super(rs -> new Producto(rs.getLong("id"), rs.getString("nombre"),
				rs.getBigDecimal("precio")),
				p -> new Object[] { p.getNombre(), p.getPrecio(), p.getId() }, "productos",
				new String[] { "nombre", "precio" });
	}

}

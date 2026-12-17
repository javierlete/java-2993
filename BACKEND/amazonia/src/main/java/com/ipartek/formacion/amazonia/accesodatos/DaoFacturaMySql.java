package com.ipartek.formacion.amazonia.accesodatos;

import static com.ipartek.formacion.bibliotecas.accesodatos.Configuracion.*;

import java.util.Optional;

import com.ipartek.formacion.amazonia.modelos.Cliente;
import com.ipartek.formacion.amazonia.modelos.Factura;
import com.ipartek.formacion.amazonia.modelos.Factura.Linea;
import com.ipartek.formacion.amazonia.modelos.Producto;
import com.ipartek.formacion.bibliotecas.accesodatos.MapeadorSelect;

public class DaoFacturaMySql implements DaoFactura {
	private static final String SQL_SELECT_ID_LINEAS = """
			SELECT
			    id, nombre, precio, cantidad
			FROM
			    facturas_tiene_productos fp
			        JOIN
			    productos p ON fp.productos_id = p.id
			WHERE
				facturas_id = ?;
			""";

	private static final String SQL_SELECT_ID = """
			SELECT
			    f.id AS f_id,
			    f.numero AS f_numero,
			    f.fecha AS f_fecha,
			    c.id AS c_id,
			    c.nombre AS c_nombre,
			    c.apellidos AS c_apellidos,
			    c.nif AS c_nif
			FROM
			    facturas f
			        JOIN
			    clientes c ON f.clientes_id = c.id
			WHERE
			    f.id = ?;
			""";
	
	private static final String SQL_ULTIMO_NUMERO_FACTURA = """
			SELECT 
			    MAX(numero)
			FROM
			    facturas
			WHERE
				numero LIKE CONCAT(EXTRACT(YEAR FROM CURRENT_DATE), '-____');
			""";

	public static final MapeadorSelect<Factura> MAPEADOR_OBTENER_POR_ID = rs -> {
// @formatter:off
			Cliente cliente = new Cliente(
					rs.getLong("c_id"),
					rs.getString("c_nombre"),
					rs.getString("c_apellidos"), 
					rs.getString("c_nif"));
			
			return new Factura(
					rs.getLong("f_id"), 
					rs.getString("f_numero"),
					rs.getDate("f_fecha").toLocalDate(),
					cliente);
			// @formatter:on
	};

	public static final MapeadorSelect<Linea> MAPEADOR_OBTENER_POR_ID_LINEAS = rs -> {
		// @formatter:off
		Producto producto = new Producto(
				rs.getLong("id"), 
				rs.getString("nombre"),
				rs.getBigDecimal("precio"));
		return new Linea(producto, rs.getInt("cantidad"));
		// @formatter:on
	};

	@Override
	public Optional<Factura> obtenerPorId(Long id) {
		Optional<Factura> factura = JDBC.ejecutarConsultaUno(SQL_SELECT_ID,
				MAPEADOR_OBTENER_POR_ID, id);

		if (factura.isPresent()) {
			Iterable<Linea> lineas = JDBC.ejecutarConsulta(SQL_SELECT_ID_LINEAS,
					MAPEADOR_OBTENER_POR_ID_LINEAS, id);

			for (Linea linea : lineas) {
				factura.get().getLineas().add(linea);
			}
		}

		return factura;
	}

	@Override
	public Factura insertar(Factura factura) {
		Optional<Long> id = JDBC.ejecutarCambio(
				"INSERT INTO facturas (numero, fecha, clientes_id) VALUES (?,?,?)",
				factura.getNumero(), factura.getFecha(), factura.getCliente().getId());

		factura.setId(id.get());

		for (Linea linea : factura.getLineas()) {
			JDBC.ejecutarCambio(
					"INSERT INTO facturas_tiene_productos (facturas_id, productos_id, cantidad) VALUES (?,?,?)",
					factura.getId(), linea.getProducto().getId(), linea.getCantidad());
		}

		return factura;
	}

	@Override
	public Optional<String> ultimoNumeroFacturaDeEsteAnyo() {
		return JDBC.ejecutarConsultaUno(SQL_ULTIMO_NUMERO_FACTURA, rs -> rs.getString(1));
	}

}

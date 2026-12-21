package com.ipartek.formacion.amazonia.accesodatos;

import static com.ipartek.formacion.bibliotecas.accesodatos.Configuracion.*;

import java.util.Optional;

import com.ipartek.formacion.amazonia.modelos.Cliente;
import com.ipartek.formacion.amazonia.modelos.Factura;
import com.ipartek.formacion.amazonia.modelos.Factura.Linea;
import com.ipartek.formacion.amazonia.modelos.Producto;
import com.ipartek.formacion.bibliotecas.accesodatos.MapeadorSelect;

public class DaoFacturaMySql implements DaoFactura {
	private static final String SQL_SELECT_ID_LINEAS = "SELECT * FROM factura_lineas_vista WHERE f_id = ?";

	private static final String SQL_SELECT_ID = "SELECT * FROM factura_vista WHERE f_id = ?";

	private static final String SQL_ULTIMO_NUMERO_FACTURA = "SELECT ultima_factura()";

	private static final String SQL_CREAR_FACTURA = "CALL crear_factura(?)";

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
	public Factura insertarLineas(Factura factura) {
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

	@Override
	public Factura crearFactura(Long idCliente) {
		return JDBC.ejecutarConsultaUno(SQL_CREAR_FACTURA, MAPEADOR_OBTENER_POR_ID, idCliente)
				.orElse(null);
	}

}

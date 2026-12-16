package com.ipartek.formacion.amazonia.accesodatos;

import static com.ipartek.formacion.bibliotecas.accesodatos.Configuracion.*;

import java.util.Optional;

import com.ipartek.formacion.amazonia.modelos.Factura;
import com.ipartek.formacion.amazonia.modelos.Factura.Linea;

public class DaoFacturaMySql implements DaoFactura {

	@Override
	public Factura insertar(Factura factura) {
		Optional<Long> id = JDBC.ejecutarCambio("INSERT INTO facturas (numero, fecha, clientes_id) VALUES (?,?,?)", 
				factura.getNumero(), factura.getFecha(), factura.getCliente().getId());
		
		factura.setId(id.get());
		
		for(Linea linea: factura.getLineas()) {
			JDBC.ejecutarCambio("INSERT INTO facturas_tiene_productos (facturas_id, productos_id, cantidad) VALUES (?,?,?)", 
					factura.getId(), linea.getProducto().getId(), linea.getCantidad());
		}
		
		return factura;
	}

}

package com.ipartek.formacion.amazonia.accesodatos;

import java.util.Optional;

import com.ipartek.formacion.amazonia.modelos.Factura;
import com.ipartek.formacion.bibliotecas.accesodatos.Dao;

public interface DaoFactura extends Dao<Factura> {
	Optional<String> ultimoNumeroFacturaDeEsteAnyo();
	Factura crearFactura(Long idCliente);
	Factura insertarLineas(Factura factura);
}

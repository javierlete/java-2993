package com.ipartek.formacion.amazonia.presentacion.acciones;

import java.time.LocalDate;
import java.util.Optional;

import com.ipartek.formacion.amazonia.accesodatos.DaoFactura;
import com.ipartek.formacion.amazonia.modelos.Carrito;
import com.ipartek.formacion.amazonia.modelos.Cliente;
import com.ipartek.formacion.amazonia.modelos.Factura;
import com.ipartek.formacion.amazonia.modelos.Usuario;
import com.ipartek.formacion.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.bibliotecas.controladores.Ruta;
import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;

public class ComprarAccion {
	@Ruta("/comprar")
	public String comprar(ControladorFrontalParametros cfp) {
		Usuario usuario = (Usuario) cfp.sesionEntrada().get("usuario");

		if (usuario == null) {
			return "redirect:/login";
		}

		Carrito carrito = (Carrito) cfp.sesionEntrada().get("carrito");

		Optional<Cliente> cliente = usuario.getCliente();

		if (cliente.isEmpty()) {
			// TODO: llevar a formulario de registro de datos de cliente
			return "redirect:/";
		}

		Factura factura = new Factura(null, "2026-0004", LocalDate.now(), cliente.get());

		for (Carrito.Linea linea : carrito.getLineas()) {
			factura.getLineas()
					.add(new Factura.Linea(linea.getProducto(), linea.getCantidad()));
		}

		DaoFactura dao = Fabrica.fabricar("dao.factura");
		Factura facturaInsertada = dao.insertar(factura);

		return "redirect:/factura?id=" + facturaInsertada.getId();
	}

	@Ruta("/factura")
	public String factura(ControladorFrontalParametros cfp) {
		Long id = cfp.getParametroLong("id");

		DaoFactura dao = Fabrica.fabricar("dao.factura");
		Optional<Factura> factura = dao.obtenerPorId(id);

		cfp.modeloSalida().put("factura", factura.get());

		return "factura";
	}
}

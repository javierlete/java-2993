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
		Carrito carrito = (Carrito) cfp.sesionEntrada().get("carrito");

		Optional<Cliente> cliente = usuario.getCliente();

		Factura factura = new Factura(null, "2026-0001", LocalDate.now(),
				new Cliente(1L, null, null, null)); // cliente.get());

		for (Carrito.Linea linea : carrito.getLineas()) {
			factura.getLineas()
					.add(new Factura.Linea(linea.getProducto(), linea.getCantidad()));
		}

		DaoFactura dao = Fabrica.fabricar("dao.factura");
		Factura facturaInsertada = dao.insertar(factura);

		return "redirect:/";
//		return "redirect:/factura?id=" + facturaInsertada.getId();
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

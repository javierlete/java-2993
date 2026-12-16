package com.ipartek.formacion.amazonia.modelos;

import static com.ipartek.formacion.amazonia.modelos.Globales.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Factura {
	private Long id;
	private String numero;
	private LocalDate fecha;
	private Cliente cliente;
	private final Set<Linea> lineas = new HashSet<>();

	public Factura(Long id, String numero, LocalDate fecha, Cliente cliente) {
		super();
		this.id = id;
		this.numero = numero;
		this.fecha = fecha;
		this.cliente = cliente;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public Set<Linea> getLineas() {
		return lineas;
	}

	public BigDecimal getImporte() {
		return lineas.stream().map(Linea::getImporte).reduce(BigDecimal.ZERO, BigDecimal::add);
	}

	public BigDecimal getIva() {
		return getImporte().multiply(IVA);
	}

	public BigDecimal getTotal() {
		BigDecimal importe = getImporte();

		return importe.add(importe.multiply(IVA));
	}

	@Override
	public int hashCode() {
		return Objects.hash(cliente, fecha, id, lineas, numero);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Factura other = (Factura) obj;
		return Objects.equals(cliente, other.cliente) && Objects.equals(fecha, other.fecha)
				&& Objects.equals(id, other.id) && Objects.equals(lineas, other.lineas)
				&& Objects.equals(numero, other.numero);
	}

	@Override
	public String toString() {
		return String.format("Factura [id=%s, numero=%s, fecha=%s, cliente=%s, lineas=%s]", id,
				numero, fecha, cliente, lineas);
	}

	public static class Linea {

		private Producto producto;
		private Integer cantidad;

		public Linea(Producto producto, Integer cantidad) {
			super();
			this.producto = producto;
			this.cantidad = cantidad;
		}

		public Producto getProducto() {
			return producto;
		}

		public void setProducto(Producto producto) {
			this.producto = producto;
		}

		public Integer getCantidad() {
			return cantidad;
		}

		public void setCantidad(Integer cantidad) {
			this.cantidad = cantidad;
		}

		public BigDecimal getImporte() {
			return producto.getPrecio().multiply(new BigDecimal(cantidad));
		}

		public BigDecimal getIva() {
			return getImporte().multiply(IVA);
		}

		public BigDecimal getTotal() {
			return getImporte().add(getIva());
		}

		@Override
		public int hashCode() {
			return Objects.hash(cantidad, producto);
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			Linea other = (Linea) obj;
			return Objects.equals(cantidad, other.cantidad)
					&& Objects.equals(producto, other.producto);
		}

		@Override
		public String toString() {
			return String.format("Linea [producto=%s, cantidad=%s]", producto, cantidad);
		}

	}

}

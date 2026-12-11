package com.ipartek.formacion.amazonia.modelos;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;

public class Carrito {
	private static final BigDecimal IVA = new BigDecimal("0.21");

	private Collection<Linea> lineas = new ArrayList<>();

	public Collection<Linea> getLineas() {
		return lineas;
	}

	@Override
	public int hashCode() {
		return Objects.hash(lineas);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Carrito other = (Carrito) obj;
		return Objects.equals(lineas, other.lineas);
	}

	@Override
	public String toString() {
		return String.format("Carrito [lineas=%s]", lineas);
	}

	public BigDecimal getImporte() {
		return lineas.stream().map(Linea::getImporte).reduce(BigDecimal.ZERO, BigDecimal::add);

//		return lineas.stream().map(l -> l.getImporte()).reduce(BigDecimal.ZERO,
//				(suma, importe) -> suma.add(importe));
	}

	public BigDecimal getIva() {
		return getImporte().multiply(IVA);
	}

	public BigDecimal getTotal() {
		BigDecimal importe = getImporte();

		return importe.add(importe.multiply(IVA));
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

		@Override
		public String toString() {
			return String.format("Linea [producto=%s, cantidad=%s]", producto, cantidad);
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

		public BigDecimal getImporte() {
			return producto.getPrecio().multiply(new BigDecimal(cantidad));
		}

		public BigDecimal getIva() {
			return getImporte().multiply(IVA);
		}

		public BigDecimal getTotal() {
			return getImporte().add(getIva());
		}
	}
}

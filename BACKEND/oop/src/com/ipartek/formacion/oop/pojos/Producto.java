package com.ipartek.formacion.oop.pojos;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

import com.ipartek.formacion.bibliotecas.accesodatos.Identificable;

public class Producto implements Identificable<Long> {
	// CONSTANTES
	private static final RoundingMode REDONDEO = RoundingMode.HALF_UP;
	private static final int NUMERO_DECIMALES = 2;
	private static final BigDecimal IVA = new BigDecimal("0.21");
	protected static final String NOMBRE_POR_DEFECTO = "SIN NOMBRE";
	protected static final BigDecimal PRECIO_POR_DEFECTO = BigDecimal.ZERO;

	// VARIABLES DE INSTANCIA
	protected Long id;
	protected String nombre;
	protected BigDecimal precio;

	// CONSTRUCTORES
	public Producto(Long id, String nombre, BigDecimal precio) {
		setId(id);
		setNombre(nombre);
		setPrecio(precio);
	}

	public Producto(String nombre, BigDecimal precio) {
		this(null, nombre, precio);
	}

	public Producto() {
		this(null, NOMBRE_POR_DEFECTO, PRECIO_POR_DEFECTO);
	}

	// Constructor de copia
	public Producto(Producto producto) {
		this(producto.getId(), producto.getNombre(), producto.getPrecio());
	}

	// GETTERS Y SETTERS
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) throws IllegalArgumentException {
		if (nombre == null || nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre es obligatorio");
		}

		this.nombre = nombre.trim();
	}

	public BigDecimal getPrecio() {
		return precio;
	}

	public void setPrecio(BigDecimal precio) throws IllegalArgumentException {
		if (precio.compareTo(PRECIO_POR_DEFECTO) < 0) {
			throw new IllegalArgumentException("El precio debe ser 0 o más");
		}

		this.precio = precio.setScale(NUMERO_DECIMALES, REDONDEO);
	}

	public void setPrecio(double d) {
		setPrecio(BigDecimal.valueOf(d));
	}
	
	// MÉTODOS DE INSTANCIA
	public BigDecimal getIva() {
		return precio.multiply(IVA).setScale(NUMERO_DECIMALES, REDONDEO);
	}
	
	public BigDecimal getPrecioIvaIncluido() {
		return precio.add(getIva()).setScale(NUMERO_DECIMALES, REDONDEO);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, nombre, precio);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Producto other = (Producto) obj;
		return Objects.equals(id, other.id) && Objects.equals(nombre, other.nombre)
				&& Objects.equals(precio, other.precio);
	}

	@Override
	public String toString() {
		return "Producto [id=" + id + ", nombre=" + nombre + ", precio=" + precio + "]";
	}

}

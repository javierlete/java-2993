<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/vistas/includes/cabecera.jsp"%>

<c:if test="${producto != null}">
	<h2>${producto.nombre}</h2>

	<dl>
		<dt>Nombre</dt>
		<dd>${producto.nombre}</dd>
		<dt>Precio</dt>
		<dd>
			<fmt:formatNumber type="currency" value="${producto.precio}" />
		</dd>
	</dl>

	<form action="carrito/agregar">
		<input type="hidden" name="id" value="${producto.id}">
		
		<button>-</button>
		<input value="1">
		<button>+</button>
		
		<button>Agregar al carrito</button>
	</form>
</c:if>

<c:if test="${producto == null}">
	<h2>No se ha encontrado el producto</h2>
</c:if>

<%@ include file="/WEB-INF/vistas/includes/pie.jsp"%>